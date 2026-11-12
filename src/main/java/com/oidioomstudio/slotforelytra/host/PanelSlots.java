package com.oidioomstudio.slotforelytra.host;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

public final class PanelSlots {
    private PanelSlots() {
    }

    @Nullable
    public static ElytraArmorSlot find(AbstractContainerMenu menu) {
        for (Slot slot : menu.slots) {
            if (slot instanceof ElytraArmorSlot elytraSlot) {
                return elytraSlot;
            }
        }
        return null;
    }
}
