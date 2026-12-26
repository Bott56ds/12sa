package bott.crystals;

import com.mojang.blaze3d.platform.InputConstants;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class BottCrystals implements ClientModInitializer {
    public static boolean enabled = true;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("bottcrystals.txt");

    @Override
    public void onInitializeClient() {
        try {
            if (Files.exists(FILE)) enabled = Boolean.parseBoolean(Files.readString(FILE).trim());
        } catch (IOException e) {
            enabled = false;
        }
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("bottcrystals", "main"));
        KeyMapping open = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.bottcrystals.menu", InputConstants.Type.KEYBOARD, InputConstants.KEY_O, category));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.consumeClick()) client.gui.setScreen(new MenuScreen());
        });
    }

    public static void toggle() {
        enabled = !enabled;
        try {
            Files.writeString(FILE, Boolean.toString(enabled));
        } catch (IOException e) {
            System.err.println("Could not save BOTT Crystals setting: " + e);
        }
    }
}
