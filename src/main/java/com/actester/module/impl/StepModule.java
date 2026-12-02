package com.actester.module.impl;

import com.actester.module.Category;
import com.actester.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class StepModule extends Module {
    private static final double DEFAULT_STEP = 0.6;

    public StepModule() {
        super("Step", Category.MOVEMENT);
        setting("Height", 1.0, 0.6, 2.5, 0.5);
    }

    private void apply(Minecraft mc, double h) {
        if (mc.player == null) return;
        AttributeInstance a = mc.player.getAttribute(Attributes.STEP_HEIGHT);
        if (a != null) a.setBaseValue(h);
    }

    @Override
    public void onTick(Minecraft mc) {
        apply(mc, value);
    }

    @Override
    public void onDisable(Minecraft mc) {
        apply(mc, DEFAULT_STEP);
    }
}
