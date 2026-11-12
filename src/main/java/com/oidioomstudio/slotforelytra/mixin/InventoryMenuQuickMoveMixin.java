package com.oidioomstudio.slotforelytra.mixin;

import com.oidioomstudio.slotforelytra.Gliders;
import com.oidioomstudio.slotforelytra.host.ElytraArmorSlot;
import com.oidioomstudio.slotforelytra.host.PanelSlots;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuQuickMoveMixin extends AbstractContainerMenu {
    private InventoryMenuQuickMoveMixin(@Nullable MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }

    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    private void slotforelytra$quickMove(Player player, int index, CallbackInfoReturnable<ItemStack> cir) {
        ElytraArmorSlot elytraSlot = PanelSlots.find(this);
        boolean panelUsable = elytraSlot != null && elytraSlot.isActive();
        if (panelUsable && index == elytraSlot.index) {
            ItemStack source = elytraSlot.getItem();
            if (source.isEmpty()) {
                return;
            }
            ItemStack before = source.copy();
            if (!this.moveItemStackTo(source, 9, 45, false)) {
                cir.setReturnValue(ItemStack.EMPTY);
                return;
            }
            slotforelytra$finish(elytraSlot, player, source, before, cir);
            return;
        }
        if (index < 9 || index > 45) {
            return;
        }
        Slot sourceSlot = this.slots.get(index);
        ItemStack source = sourceSlot.getItem();
        if (!Gliders.isChestGlider(source)) {
            return;
        }
        ItemStack before = source.copy();
        boolean moved = false;
        if (panelUsable && !elytraSlot.hasItem() && elytraSlot.mayPlace(source)) {
            moved = this.moveItemStackTo(source, elytraSlot.index, elytraSlot.index + 1, false);
        } else if (player.getItemBySlot(EquipmentSlot.CHEST).isEmpty() && !player.isEquippableInSlot(source, EquipmentSlot.CHEST)) {
            moved = index == 45 ? this.moveItemStackTo(source, 9, 45, false) : (index < 36 ? this.moveItemStackTo(source, 36, 45, false) : this.moveItemStackTo(source, 9, 36, false));
        } else {
            return;
        }
        if (!moved) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }
        slotforelytra$finish(sourceSlot, player, source, before, cir);
    }

    @Unique
    private static void slotforelytra$finish(Slot slot, Player player, ItemStack source, ItemStack before, CallbackInfoReturnable<ItemStack> cir) {
        if (source.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY, before);
        } else {
            slot.setChanged();
        }
        if (source.getCount() == before.getCount()) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }
        slot.onTake(player, source);
        cir.setReturnValue(before);
    }
}
