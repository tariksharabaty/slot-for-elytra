package com.oidioomstudio.slotforelytra.host;

import com.oidioomstudio.slotforelytra.Gliders;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class GliderExclusivity {
    private GliderExclusivity() {
    }

    public static boolean wearsGliderElsewhere(Player player) {
        return Gliders.isGlider(player.getItemBySlot(EquipmentSlot.BODY));
    }
}
