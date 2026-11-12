package com.oidioomstudio.slotforelytra.mixin.client;

import com.oidioomstudio.slotforelytra.client.ElytraSlotClickGuard;
import com.oidioomstudio.slotforelytra.client.RecipeBookAware;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractRecipeBookScreen.class)
public abstract class RecipeBookScreenMixin implements RecipeBookAware {
    @Shadow
    @Final
    private RecipeBookComponent<?> recipeBookComponent;

    @Override
    public boolean slotforelytra$isRecipeBookOpen() {
        return this.recipeBookComponent != null && this.recipeBookComponent.isVisible();
    }

    @Inject(method = "hasClickedOutside", at = @At("HEAD"), cancellable = true)
    private void slotforelytra$nearElytraSlotIsInside(double mouseX, double mouseY, int guiLeft, int guiTop, CallbackInfoReturnable<Boolean> cir) {
        AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
        if (ElytraSlotClickGuard.nearElytraSlot(screen.getMenu(), guiLeft, guiTop, mouseX, mouseY)) {
            cir.setReturnValue(false);
        }
    }
}
