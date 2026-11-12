package com.oidioomstudio.slotforelytra;

import com.oidioomstudio.slotforelytra.config.SlotForElytraConfig;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SlotForElytraMod implements ModInitializer {
    public static final String MOD_ID = "slotforelytra";
    public static final String MOD_NAME = "Slot for Elytra";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        SlotForElytraConfig.load();

        LOGGER.info("[{}] Initialized successfully.", MOD_NAME);
    }
}
