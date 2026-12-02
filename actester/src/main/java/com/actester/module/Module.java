package com.actester.module;

import net.minecraft.client.Minecraft;

public abstract class Module {
    public final String name;
    public final Category category;
    private boolean enabled;

    // Optional single numeric setting
    public boolean hasValue = false;
    public String valueName = "";
    public double value, min, max, step;

    protected Module(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    protected void setting(String valueName, double def, double min, double max, double step) {
        this.hasValue = true;
        this.valueName = valueName;
        this.value = def;
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public void adjust(int dir) {
        double v = value + dir * step;
        value = Math.round(Math.max(min, Math.min(max, v)) * 100.0) / 100.0;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        enabled = !enabled;
        Minecraft mc = Minecraft.getInstance();
        if (enabled) onEnable(mc); else onDisable(mc);
    }

    public void onEnable(Minecraft mc) {}
    public void onDisable(Minecraft mc) {}
    public void onTick(Minecraft mc) {}
}
