package com.oidioomstudio.slotforelytra.client;

public final class ElytraPanelLayout {
    public static final int PANEL_SIZE = 32;
    public static final int SLOT_INSET = 8;

    private ElytraPanelLayout() {
    }

    public static boolean recipeBookOpen(Object screen) {
        if (screen instanceof RecipeBookAware aware) {
            return aware.slotforelytra$isRecipeBookOpen();
        }
        return false;
    }

    public static int panelLeft(int leftPos, int imageWidth, boolean recipeBookOpen) {
        return leftPos + panelOffset(imageWidth, recipeBookOpen);
    }

    public static int slotX(int imageWidth, boolean recipeBookOpen) {
        return panelOffset(imageWidth, recipeBookOpen) + 8;
    }

    public static int slotY() {
        return 8;
    }

    private static int panelOffset(int imageWidth, boolean recipeBookOpen) {
        return recipeBookOpen ? imageWidth + 1 : -33;
    }
}
