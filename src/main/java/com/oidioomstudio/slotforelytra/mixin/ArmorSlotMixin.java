package com.oidioomstudio.slotforelytra.mixin;

import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.host.GliderExclusivity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ArmorSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorSlot.class)
public abstract class ArmorSlotMixin {
    @Shadow
    @Final
    private LivingEntity owner;

    @Shadow
    @Final
    private EquipmentSlot slot;

    @Inject(method = "mayPlace", at = @At("RETURN"), cancellable = true)
    private void slotforelytra$blockSecondGlider(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() || this.slot != EquipmentSlot.CHEST || !Gliders.isGlider(stack)) {
            return;
        }
        if (this.owner instanceof Player player && GliderExclusivity.wearsGliderElsewhere(player)) {
            cir.setReturnValue(false);
        }
    }
}
