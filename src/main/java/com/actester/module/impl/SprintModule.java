package com.actester.module.impl;

import com.actester.module.Category;
import com.actester.module.Module;
import net.minecraft.client.Minecraft;

public class SprintModule extends Module {
    public SprintModule() {
        super("Auto Sprint", Category.MOVEMENT);
    }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player != null && mc.options.keyUp.isDown() && !mc.player.isShiftKeyDown()) {
            mc.player.setSprinting(true);
        }
    }
}
