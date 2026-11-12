package com.oidioomstudio.slotforelytra.mixin.client;

import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.client.ElytraRenderHolder;
import com.oidioomstudio.slotforelytra.client.EquippedElytraRender;
import com.oidioomstudio.slotforelytra.config.SlotForElytraConfig;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    private void slotforelytra$captureAvatarElytra(Avatar entity, AvatarRenderState state, float partialTick, CallbackInfo ci) {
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
