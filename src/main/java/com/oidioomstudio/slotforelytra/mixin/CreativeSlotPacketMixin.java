package com.oidioomstudio.slotforelytra.mixin;

import com.oidioomstudio.slotforelytra.host.ElytraArmorSlot;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.game.ServerboundSetCreativeModeSlotPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class CreativeSlotPacketMixin {
    @Shadow
    public ServerPlayer player;

    @Inject(method = "handleSetCreativeModeSlot", at = @At("HEAD"), cancellable = true)
    private void slotforelytra$handleElytraSlot(ServerboundSetCreativeModeSlotPacket packet, CallbackInfo ci) {
        short slotNum = packet.slotNum();
        if (slotNum <= 45) {
            return;
        }
        PacketUtils.ensureRunningOnSameThread(packet, (ServerGamePacketListenerImpl) (Object) this, (ServerLevel) this.player.level());
        if (slotNum >= this.player.inventoryMenu.slots.size()) {
            return;
        }
        Slot slot = this.player.inventoryMenu.getSlot(slotNum);
        if (!(slot instanceof ElytraArmorSlot)) {
            return;
        }
        ci.cancel();
        if (!this.player.hasInfiniteMaterials()) {
            return;
        }
        ItemStack stack = packet.itemStack();
        if (!stack.isItemEnabled(this.player.level().enabledFeatures())) {
            return;
        }
        if (!stack.isEmpty() && stack.getCount() > stack.getMaxStackSize()) {
            return;
        }
        slot.setByPlayer(stack);
        this.player.inventoryMenu.setRemoteSlot(slotNum, stack);
        this.player.inventoryMenu.broadcastChanges();
    }
}
