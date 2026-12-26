package bott.crystals;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("BOTT Crystal Optimizer"));
    }

    @Override
    protected void init() {
        addRenderableWidget(Button.builder(label(), button -> {
            BottCrystals.toggle();
            button.setMessage(label());
        }).bounds(width / 2 - 100, height / 2 - 22, 200, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
            .bounds(width / 2 - 100, height / 2 + 2, 200, 20).build());
    }

    private static Component label() {
        return Component.literal("Crystal Optimizer: " + (BottCrystals.enabled ? "ON" : "OFF"));
    }
}
