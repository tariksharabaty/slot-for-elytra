package com.oidioomstudio.slotforelytra.client;

import com.oidioomstudio.slotforelytra.host.ElytraArmorSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public final class ElytraSlotClickGuard {
    private static final int MARGIN = 8;
    private static final int SLOT_BOX = 18;

    private ElytraSlotClickGuard() {
    }

    public static boolean nearElytraSlot(AbstractContainerMenu menu, int guiLeft, int guiTop, double mouseX, double mouseY) {
        for (Slot slot : menu.slots) {
            if (slot instanceof ElytraArmorSlot elytraSlot && elytraSlot.isActive()) {
                int left = guiLeft + slot.x - 1 - MARGIN;
                int top = guiTop + slot.y - 1 - MARGIN;
                if (mouseX >= left && mouseX < left + SLOT_BOX + MARGIN * 2 &&
                    mouseY >= top && mouseY < top + SLOT_BOX + MARGIN * 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
