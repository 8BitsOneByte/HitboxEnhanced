package org.exmple.hitboxenhanced.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class HitboxenhancedClient implements ClientModInitializer {
    private static final KeyMapping OPEN_CONFIG_SCREEN = KeyBindingHelper.registerKeyBinding(
        new KeyMapping(
            "key.hitboxenhanced.open_whitelist",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F7,
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("hitboxenhanced", "config"))
        )
    );

    @Override
    public void onInitializeClient() {
        HitboxISpToggles.loadWhitelistFromDisk();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_CONFIG_SCREEN.consumeClick()) {
                client.setScreen(new HitboxenhancedScreen(client.screen));
            }
        });
    }
}
