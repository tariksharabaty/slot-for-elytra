package com.oidioomstudio.slotforelytra.mixin;

import com.oidioomstudio.slotforelytra.Gliders;
import java.util.function.BiConsumer;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStack.class)
public abstract class ItemStackModifierMixin {
    @Unique
    private static final String SLOTFORELYTRA$ID_SUFFIX = "/slotforelytra_body";

    @Inject(method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlot;Ljava/util/function/BiConsumer;)V", at = @At("HEAD"), cancellable = true)
    private void slotforelytra$bodyGliderKeepsChestModifiers(EquipmentSlot slot, BiConsumer<Holder<Attribute>, AttributeModifier> consumer, CallbackInfo ci) {
        if (slot != EquipmentSlot.BODY) {
            return;
        }
        ItemStack self = (ItemStack) (Object) this;
        if (!Gliders.isChestGlider(self)) {
            return;
        }
        ci.cancel();
        self.forEachModifier(EquipmentSlot.CHEST, (attribute, modifier) ->
                consumer.accept((Holder<Attribute>) attribute, new AttributeModifier(modifier.id().withSuffix(SLOTFORELYTRA$ID_SUFFIX), modifier.amount(), modifier.operation()))
        );
    }
}
