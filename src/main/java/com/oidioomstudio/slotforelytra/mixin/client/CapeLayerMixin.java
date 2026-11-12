package com.oidioomstudio.slotforelytra.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.client.ElytraRenderHolder;
import com.oidioomstudio.slotforelytra.config.SlotForElytraConfig;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeLayer.class)
public abstract class CapeLayerMixin {
    @Inject(method = "submit", at = @At("HEAD"), cancellable = true)
    private void slotforelytra$hideCapeUnderElytra(PoseStack poseStack, SubmitNodeCollector collector, int packedLight, AvatarRenderState renderState, float yRot, float xRot, CallbackInfo ci) {
        if (!SlotForElytraConfig.get().hideCapeUnderElytra) {
            return;
        }
        if (renderState instanceof ElytraRenderHolder holder && Gliders.isGlider(holder.slotforelytra$getElytra())) {
            ci.cancel();
        }
    }
}
