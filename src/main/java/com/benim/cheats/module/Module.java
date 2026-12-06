package com.benim.cheats.module;

import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    public final String name;
    public final Category category;
    public final List<Setting> settings = new ArrayList<>();
    protected final Minecraft mc = Minecraft.getInstance();
    private boolean enabled;
    public boolean ticked;
    public int errors;

    protected Module(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    protected Setting add(Setting s) {
        settings.add(s);
        return s;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        System.out.println("[Cheats] " + name + (value ? " AÇIK" : " KAPALI"));
        if (value) onEnable();
        else onDisable();
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    /** Sadece açıkken ve oyundayken çağrılır. */
    public void onTick() {
    }
}
