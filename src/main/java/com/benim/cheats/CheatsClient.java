package com.benim.cheats;

import com.benim.cheats.gui.ClickGui;
import com.benim.cheats.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class CheatsClient implements ClientModInitializer {
    /** GLFW_KEY_RIGHT_SHIFT */
    private static final int RIGHT_SHIFT = 344;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        KeyMapping openKey = new KeyMapping("key.cheats.gui", RIGHT_SHIFT, KeyMapping.Category.MISC);
        KeyMappingHelper.registerKeyMapping(openKey);

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openKey.consumeClick()) {
                mc.setScreenAndShow(new ClickGui());
            }
            ModuleManager.tick(mc);
        });
    }
}
