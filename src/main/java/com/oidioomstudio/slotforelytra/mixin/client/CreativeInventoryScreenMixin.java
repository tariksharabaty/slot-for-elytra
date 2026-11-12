package com.oidioomstudio.slotforelytra.mixin.client;

import com.oidioomstudio.slotforelytra.host.ElytraArmorSlot;
import com.oidioomstudio.slotforelytra.host.PanelSlots;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeInventoryScreenMixin extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> {
    @Unique
    private static final Identifier SLOTFORELYTRA$TAB_INVENTORY_TEXTURE = Identifier.fromNamespaceAndPath("minecraft", "textures/gui/container/creative_inventory/tab_inventory.png");

    @Shadow
    private static CreativeModeTab selectedTab;

    private CreativeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Inject(method = "selectTab", at = @At("TAIL"))
    private void slotforelytra$wrapElytraSlot(CreativeModeTab tab, CallbackInfo ci) {
        if (tab.getType() != CreativeModeTab.Type.INVENTORY) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        ElytraArmorSlot elytraSlot = PanelSlots.find(player.inventoryMenu);
        if (elytraSlot == null || !elytraSlot.isActive()) {
            return;
        }
        this.menu.slots.removeIf(slot -> slot.getContainerSlot() == elytraSlot.index);
        this.menu.slots.add(new CreativeModeInventoryScreen.SlotWrapper(elytraSlot, elytraSlot.index, 127, 20));
    }

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void slotforelytra$drawSlotFrame(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (selectedTab == null || selectedTab.getType() != CreativeModeTab.Type.INVENTORY) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        ElytraArmorSlot elytraSlot = PanelSlots.find(player.inventoryMenu);
        if (elytraSlot == null || !elytraSlot.isActive()) {
            return;
        }
        graphics.blit(RenderPipelines.GUI_TEXTURED, SLOTFORELYTRA$TAB_INVENTORY_TEXTURE, this.leftPos + 126, this.topPos + 19, 34.0f, 19.0f, 18, 18, 256, 256);
    }
}
