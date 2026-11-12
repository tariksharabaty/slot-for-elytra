package com.oidioomstudio.slotforelytra.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.host.GliderExclusivity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityEquipMixin {
    @ModifyExpressionValue(method = "onEquipItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/equipment/Equippable;slot()Lnet/minecraft/world/entity/EquipmentSlot;"))
    private EquipmentSlot slotforelytra$equipSoundInBodySlot(EquipmentSlot original, EquipmentSlot slot, ItemStack oldItem, ItemStack newItem) {
        return original == EquipmentSlot.CHEST && slot == EquipmentSlot.BODY && Gliders.isGlider(newItem) ? EquipmentSlot.BODY : original;
    }

    @ModifyExpressionValue(method = "onEquipItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;doesEmitEquipEvent(Lnet/minecraft/world/entity/EquipmentSlot;)Z"))
    private boolean slotforelytra$emitEquipEventForBodyGlider(boolean original, EquipmentSlot slot, ItemStack oldItem, ItemStack newItem) {
        if (original || slot != EquipmentSlot.BODY || !((Object) this instanceof Player)) {
            return original;
        }
        return Gliders.isGlider(newItem) || Gliders.isGlider(oldItem);
    }

    @Inject(method = "isEquippableInSlot", at = @At("RETURN"), cancellable = true)
    private void slotforelytra$blockSecondGlider(ItemStack stack, EquipmentSlot slot, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() || slot != EquipmentSlot.CHEST || !Gliders.isGlider(stack)) {
            return;
        }
        LivingEntity self = (LivingEntity) (Object) this;
        if (self instanceof Player player && GliderExclusivity.wearsGliderElsewhere(player)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "canEquipWithDispenser", at = @At("RETURN"), cancellable = true)
    private void slotforelytra$blockDispenserSecondGlider(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() || !Gliders.isChestGlider(stack)) {
            return;
        }
        LivingEntity self = (LivingEntity) (Object) this;
        if (self instanceof Player player && GliderExclusivity.wearsGliderElsewhere(player)) {
            cir.setReturnValue(false);
        }
    }
}
