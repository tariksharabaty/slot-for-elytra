package com.oidioomstudio.slotforelytra.mixin.client;

import com.oidioomstudio.slotforelytra.client.ElytraRenderHolder;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(HumanoidRenderState.class)
public abstract class HumanoidRenderStateMixin implements ElytraRenderHolder {
    @Unique
    private ItemStack slotforelytra$elytra = ItemStack.EMPTY;

    @Override
    public ItemStack slotforelytra$getElytra() {
        return this.slotforelytra$elytra;
    }

    @Override
    public void slotforelytra$setElytra(ItemStack stack) {
        this.slotforelytra$elytra = stack;
    }
}
