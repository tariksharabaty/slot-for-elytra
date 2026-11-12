package com.oidioomstudio.slotforelytra.client;

import com.oidioomstudio.slotforelytra.SlotForElytraMod;
import com.oidioomstudio.olib.gui.OConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class SlotForElytraModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new OConfigScreen(parent, SlotForElytraMod.MOD_ID);
    }
}
