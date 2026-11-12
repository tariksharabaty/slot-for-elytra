package com.oidioomstudio.slotforelytra.mixin.client;

import com.oidioomstudio.slotforelytra.host.ElytraArmorSlot;
import com.oidioomstudio.slotforelytra.host.PanelSlots;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractContainerScreen<InventoryMenu> {
    @Unique
    private static final Identifier SLOTFORELYTRA$INVENTORY_TEXTURE = Identifier.fromNamespaceAndPath("minecraft", "textures/gui/container/inventory.png");

    private InventoryScreenMixin(InventoryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void slotforelytra$drawSlot(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        ElytraArmorSlot slot = PanelSlots.find(this.menu);
        if (slot == null || !slot.isActive()) {
            return;
        }
        // Slot is at (77, 44), directly above off-hand slot (77, 62)
        slot.slotforelytra$moveTo(77, 44);

        // Draw off-hand style slot frame at (76, 43) directly above off-hand slot
        graphics.blit(RenderPipelines.GUI_TEXTURED, SLOTFORELYTRA$INVENTORY_TEXTURE, this.leftPos + 76, this.topPos + 43, 76.0f, 61.0f, 18, 18, 256, 256);
    }
}
