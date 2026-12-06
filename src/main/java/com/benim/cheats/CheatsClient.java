package com.benim.cheats;

import com.benim.cheats.gui.ClickGui;
import com.benim.cheats.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public class CheatsClient implements ClientModInitializer {
    /** SDL_SCANCODE_RSHIFT. InputConstants.isKeyDown SDL tarama kodu ister, GLFW kodu değil. */
    private static final int OPEN_KEY = 229;
    private boolean wasDown;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            // Tuş atamasına bağlı değil: tuşun o an basılı olup olmadığına bakar
            boolean down = InputConstants.isKeyDown(OPEN_KEY);
            if (down && !wasDown && mc.player != null) {
                mc.setScreenAndShow(new ClickGui());
            }
            wasDown = down;
            ModuleManager.tick(mc);
        });
    }
}
