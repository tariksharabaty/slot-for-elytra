package com.oidioomstudio.slotforelytra.mixin.client;

import com.oidioomstudio.slotforelytra.client.ElytraRenderHolder;
import com.oidioomstudio.slotforelytra.client.EquippedElytraRender;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidMobRenderer.class)
public abstract class HumanoidMobRendererMixin {
    @Inject(method = "extractHumanoidRenderState", at = @At("TAIL"))
    private static void slotforelytra$captureElytra(LivingEntity entity, HumanoidRenderState state, float partialTick, ItemModelResolver itemModelResolver, CallbackInfo ci) {
        if (!(state instanceof ElytraRenderHolder holder)) {
            return;
        }
        holder.slotforelytra$setElytra(ItemStack.EMPTY);
        if (entity instanceof Player player) {
            ItemStack elytra = EquippedElytraRender.resolve(player);
            if (!elytra.isEmpty()) {
                holder.slotforelytra$setElytra(elytra.copy());
            }
        }
    }
}
