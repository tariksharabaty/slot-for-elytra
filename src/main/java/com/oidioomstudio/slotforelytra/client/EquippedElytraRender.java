package com.oidioomstudio.slotforelytra.client;

import com.oidioomstudio.slotforelytra.Gliders;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class EquippedElytraRender {
    private EquippedElytraRender() {
    }

    public static ItemStack resolve(Player player) {
        ItemStack body = player.getItemBySlot(EquipmentSlot.BODY);
        if (Gliders.isGlider(body)) {
            return body;
        }
        return ItemStack.EMPTY;
    }
}
