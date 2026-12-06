package com.benim.cheats.module;

import com.benim.cheats.module.impl.*;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    public static final List<Module> MODULES = new ArrayList<>();
    public static MobEsp mobEsp;

    private ModuleManager() {
    }

    public static void init() {
        mobEsp = new MobEsp();
        MODULES.add(new KillAura());
        MODULES.add(new CrystalAura());
        MODULES.add(new AutoTotem());
        MODULES.add(new AutoShield());
        MODULES.add(new Flight());
        MODULES.add(new BoatFly());
        MODULES.add(new Jesus());
        MODULES.add(new Reach());
        MODULES.add(new Tunnel());
        MODULES.add(mobEsp);
        MODULES.add(new Fullbright());
    }

    public static List<Module> byCategory(Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : MODULES) {
            if (m.category == c) out.add(m);
        }
        return out;
    }

    public static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) return;
        for (Module m : MODULES) {
            if (!m.isEnabled()) continue;
            if (!m.ticked) {
                m.ticked = true;
                System.out.println("[Cheats] " + m.name + " ilk tick çalıştı");
            }
            try {
                m.onTick();
            } catch (Throwable t) {
                if (m.errors++ < 3) {
                    System.out.println("[Cheats] " + m.name + " hata:");
                    t.printStackTrace(System.out);
                }
            }
        }
    }
}
