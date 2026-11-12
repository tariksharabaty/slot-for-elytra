package com.oidioomstudio.slotforelytra.mixin;

import com.oidioomstudio.slotforelytra.Gliders;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.stats.Stats;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.equipment.Equippable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Equippable.class, priority = 500)
public abstract class EquippableSwapMixin {
    @Inject(method = "swapWithEquipmentSlot", at = @At("HEAD"), cancellable = true)
    private void slotforelytra$swapIntoElytraSlot(ItemStack stack, Player player, CallbackInfoReturnable<InteractionResult> cir) {
        Equippable self = (Equippable) (Object) this;
        if (self.slot() != EquipmentSlot.CHEST || !Gliders.isGlider(stack)) {
            return;
        }
        if (Gliders.isGlider(player.getItemBySlot(EquipmentSlot.CHEST))) {
            return;
        }
        if (!player.canUseSlot(EquipmentSlot.CHEST) || !self.canBeEquippedBy(player.typeHolder())) {
            return;
        }
        ItemStack equipped = player.getItemBySlot(EquipmentSlot.BODY);
        if (EnchantmentHelper.has(equipped, (DataComponentType<?>) EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE) && !player.isCreative()
                || ItemStack.isSameItemSameComponents(stack, equipped)) {
            cir.setReturnValue(InteractionResult.FAIL);
            return;
        }
        if (!player.level().isClientSide()) {
            player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
        }
        if (stack.getCount() <= 1) {
            ItemStack toHand = equipped.isEmpty() ? stack : equipped.copyAndClear();
            ItemStack toEquip = player.isCreative() ? stack.copy() : stack.copyAndClear();
            player.setItemSlot(EquipmentSlot.BODY, toEquip);
            cir.setReturnValue(InteractionResult.SUCCESS.heldItemTransformedTo(toHand));
        } else {
            ItemStack displaced = equipped.copyAndClear();
            ItemStack toEquip = stack.consumeAndReturn(1, (LivingEntity) player);
            player.setItemSlot(EquipmentSlot.BODY, toEquip);
            if (!player.getInventory().add(displaced)) {
                player.drop(displaced, false, Prediction.PREDICTED);
            }
            cir.setReturnValue(InteractionResult.SUCCESS.heldItemTransformedTo(stack));
        }
    }
}
