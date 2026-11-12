package com.oidioomstudio.slotforelytra.client;

import com.oidioomstudio.slotforelytra.SlotForElytraMod;
import com.oidioomstudio.slotforelytra.config.SlotForElytraConfig;
import com.oidioomstudio.olib.api.OConfigRegistry;
import com.oidioomstudio.olib.api.OConfigCategory;
import com.oidioomstudio.olib.api.OModConfig;
import com.oidioomstudio.olib.api.options.BooleanOption;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.network.chat.Component;

public class SlotForElytraClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        registerConfig();
    }

    private static void registerConfig() {
        SlotForElytraConfig.Data cfg = SlotForElytraConfig.get();

        OConfigRegistry.register(
                OModConfig.builder(SlotForElytraMod.MOD_ID, Component.translatable("slotforelytra.config.title"), "1.1.2")
                        .category(OConfigCategory.builder("general", Component.translatable("slotforelytra.config.general"))
                                .group("features", Component.translatable("slotforelytra.config.features"), g -> g
                                        .add(BooleanOption.builder("show_panel", Component.translatable("slotforelytra.config.show_panel"))
                                                .description(Component.translatable("slotforelytra.config.show_panel.desc"))
                                                .defaultValue(cfg.showInventoryPanel)
                                                .getter(() -> cfg.showInventoryPanel)
                                                .setter(v -> cfg.showInventoryPanel = v)
                                                .build())
                                        .add(BooleanOption.builder("hide_cape", Component.translatable("slotforelytra.config.hide_cape"))
                                                .description(Component.translatable("slotforelytra.config.hide_cape.desc"))
                                                .defaultValue(cfg.hideCapeUnderElytra)
                                                .getter(() -> cfg.hideCapeUnderElytra)
                                                .setter(v -> cfg.hideCapeUnderElytra = v)
                                                .build())
                                )
                                .build())
                        .onSave(SlotForElytraConfig::save)
                        .build()
        );
    }
}
