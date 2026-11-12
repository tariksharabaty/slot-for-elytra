package com.oidioomstudio.slotforelytra.config;

import com.oidioomstudio.olib.config.OConfigHolder;

public final class SlotForElytraConfig {
    public static class Data {
        public boolean showInventoryPanel = true;
        public boolean hideCapeUnderElytra = true;
    }

    private static final OConfigHolder<Data> HOLDER = new OConfigHolder<>(
            "slotforelytra",
            Data.class,
            Data::new
    );

    private static Data current = new Data();

    public static void load() {
        current = HOLDER.load();
    }

    public static void save() {
        HOLDER.save();
    }

    public static Data get() {
        if (current == null) {
            load();
        }
        return current;
    }
}
