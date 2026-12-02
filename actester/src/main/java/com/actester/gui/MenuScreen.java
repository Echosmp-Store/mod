package com.actester.gui;

import com.actester.module.Category;
import com.actester.module.Module;
import com.actester.module.ModuleManager;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    private static Category selected = Category.MOVEMENT;

    public MenuScreen() {
        super(Component.literal("AC Tester"));
    }

    @Override
    protected void init() {
        build();
    }

    private void build() {
        clearWidgets();

        // Category tabs across the top
        Category[] cats = Category.values();
        int tabW = 70, gap = 4;
        int totalW = cats.length * tabW + (cats.length - 1) * gap;
        int x = (this.width - totalW) / 2;
        for (Category c : cats) {
            Button tab = Button.builder(
                    Component.literal(c == selected ? "[" + c.label + "]" : c.label),
                    b -> { selected = c; build(); })
                    .bounds(x, 20, tabW, 20).build();
            addRenderableWidget(tab);
            x += tabW + gap;
        }

        // Alphabetical module list for the selected tab
        int y = 50;
        int cx = this.width / 2;
        for (Module m : ModuleManager.in(selected)) {
            Button toggle = Button.builder(label(m), b -> {
                        m.toggle();
                        b.setMessage(label(m));
                    })
                    .bounds(cx - 100, y, 150, 20).build();
            addRenderableWidget(toggle);

            if (m.hasValue) {
                Button minus = Button.builder(Component.literal("-"), b -> {
                            m.adjust(-1);
                            build();
                        }).bounds(cx + 54, y, 20, 20).build();
                Button val = Button.builder(Component.literal(m.valueName + ": " + m.value), b -> {})
                        .bounds(cx + 76, y, 90, 20).build();
                val.active = false;
                Button plus = Button.builder(Component.literal("+"), b -> {
                            m.adjust(1);
                            build();
                        }).bounds(cx + 168, y, 20, 20).build();
                addRenderableWidget(minus);
                addRenderableWidget(val);
                addRenderableWidget(plus);
            }
            y += 24;
        }
    }

    private Component label(Module m) {
        return Component.literal(m.name + ": " + (m.isEnabled() ? "ON" : "OFF"));
    }
}
