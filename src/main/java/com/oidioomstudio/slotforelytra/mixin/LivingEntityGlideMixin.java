package com.oidioomstudio.slotforelytra.mixin;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityGlideMixin {
    @Inject(method = "canGlideUsing", at = @At("RETURN"), cancellable = true)
    private static void slotforelytra$glideFromBodySlot(ItemStack stack, EquipmentSlot slot, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() || slot != EquipmentSlot.BODY) {
            return;
        }
        if (!stack.has(DataComponents.GLIDER) || stack.nextDamageWillBreak()) {
            return;
        }
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable != null && equippable.slot() == EquipmentSlot.CHEST) {
            cir.setReturnValue(true);
        }
    }
}
