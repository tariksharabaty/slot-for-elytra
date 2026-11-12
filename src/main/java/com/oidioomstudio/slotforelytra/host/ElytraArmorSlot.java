package com.oidioomstudio.slotforelytra.host;

import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.SlotForElytraMod;
import com.oidioomstudio.slotforelytra.config.SlotForElytraConfig;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ArmorSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

public final class ElytraArmorSlot extends ArmorSlot {
    private static final Identifier EMPTY_ICON = SlotForElytraMod.id("container/slot/elytra");
    private final Player owner;

    public ElytraArmorSlot(Inventory inventory, Player owner, int x, int y) {
        super((Container) inventory, (LivingEntity) owner, EquipmentSlot.BODY, 41, x, y, EMPTY_ICON);
        this.owner = owner;
    }

    public void slotforelytra$moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        if (!Gliders.isChestGlider(stack)) {
            return false;
        }
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null || !equippable.canBeEquippedBy(this.owner.typeHolder())) {
            return false;
        }
        return !Gliders.isGlider(this.owner.getItemBySlot(EquipmentSlot.CHEST));
    }

    @Override
    public boolean isActive() {
        return SlotForElytraConfig.get().showInventoryPanel;
    }
}
