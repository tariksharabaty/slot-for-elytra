package com.oidioomstudio.slotforelytra.mixin;

import com.oidioomstudio.slotforelytra.host.ElytraArmorSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = InventoryMenu.class, priority = 500)
public abstract class InventoryMenuSlotMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void slotforelytra$addElytraSlot(Inventory inventory, boolean active, Player player, CallbackInfo ci) {
        InventoryMenu self = (InventoryMenu) (Object) this;
        self.addSlot(new ElytraArmorSlot(inventory, player, 77, 44));
    }
}
