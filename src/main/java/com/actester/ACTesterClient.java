package com.actester;

import com.actester.gui.MenuScreen;
import com.actester.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class ACTesterClient implements ClientModInitializer {
    public static KeyMapping menuKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("actester", "main"));
        menuKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping("key.actester.menu", InputConstants.KEY_RSHIFT, category));

        ModuleManager.init();

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menuKey.consumeClick()) {
                if (mc.screen == null) {
                    mc.setScreen(new MenuScreen());
                }
            }
            if (mc.player != null) {
                ModuleManager.tick(mc);
            }
        });
    }
}
