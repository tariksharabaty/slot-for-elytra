package com.oidioomstudio.slotforelytra.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.client.ElytraRenderHolder;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.object.equipment.ElytraModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WingsLayer.class)
public abstract class WingsLayerMixin<S extends HumanoidRenderState, M extends EntityModel<S>> {
    @Shadow
    @Final
    private ElytraModel elytraModel;

    @Shadow
    @Final
    private ElytraModel elytraBabyModel;

    @Shadow
    @Final
    private EquipmentLayerRenderer equipmentRenderer;

    @Inject(method = "submit", at = @At("RETURN"))
    private void slotforelytra$submitSlotElytra(PoseStack poseStack, SubmitNodeCollector collector, int packedLight, S renderState, float yRot, float xRot, CallbackInfo ci) {
        if (!(renderState instanceof ElytraRenderHolder holder)) {
            return;
        }
        ItemStack elytra = holder.slotforelytra$getElytra();
        if (elytra.isEmpty() || Gliders.isGlider(renderState.chestEquipment)) {
            return;
        }
        Equippable equippable = elytra.get(DataComponents.EQUIPPABLE);
        if (equippable == null || equippable.assetId().isEmpty()) {
            return;
        }
        ElytraModel model = renderState.isBaby ? this.elytraBabyModel : this.elytraModel;
        Identifier texture = slotforelytra$playerElytraTexture(renderState);
        poseStack.pushPose();
        poseStack.translate(0.0f, 0.0f, 0.125f);
        this.equipmentRenderer.renderLayers(
                EquipmentClientInfo.LayerType.WINGS,
                equippable.assetId().get(),
                model,
                renderState,
                elytra,
                poseStack,
                collector,
                packedLight,
                texture,
                renderState.outlineColor,
                0
        );
        poseStack.popPose();
    }

    @Unique
    @Nullable
    private static Identifier slotforelytra$playerElytraTexture(HumanoidRenderState state) {
        if (state instanceof AvatarRenderState avatarState) {
            if (avatarState.skin.elytra() != null) {
                return avatarState.skin.elytra().texturePath();
            }
            if (avatarState.skin.cape() != null && avatarState.showCape) {
                return avatarState.skin.cape().texturePath();
            }
        }
        return null;
    }
}
