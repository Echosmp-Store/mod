package com.actester.module;

import com.actester.module.impl.SprintModule;
import com.actester.module.impl.StepModule;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.add(new SprintModule());
        MODULES.add(new StepModule());
    }

    public static List<Module> in(Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : MODULES) {
            if (m.category == c) out.add(m);
        }
        out.sort(Comparator.comparing(m -> m.name));
        return out;
    }

    public static void tick(Minecraft mc) {
        for (Module m : MODULES) {
            if (m.isEnabled()) m.onTick(mc);
        }
    }
}
