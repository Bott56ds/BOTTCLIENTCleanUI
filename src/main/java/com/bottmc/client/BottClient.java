package com.bottmc.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class BottClient implements ClientModInitializer {
    public static KeyBinding openMenuKey;
    public static KeyBinding openAuctionKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.bottclient.open_menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.bottclient"
        ));

        openAuctionKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.bottclient.auction_search",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            "category.bottclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            while (openMenuKey.wasPressed()) {
                client.setScreen(new BottMenuScreen());
            }
            while (openAuctionKey.wasPressed()) {
                client.setScreen(new AuctionIconPicker());
            }
        });
    }
}
