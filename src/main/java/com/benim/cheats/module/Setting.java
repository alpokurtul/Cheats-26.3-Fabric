package com.benim.cheats.module;

public class Setting {
    public final String name;
    public final boolean bool;
    public final double min;
    public final double max;
    public double value;

    private Setting(String name, boolean bool, double value, double min, double max) {
        this.name = name;
        this.bool = bool;
        this.value = value;
        this.min = min;
        this.max = max;
    }

    public static Setting num(String name, double value, double min, double max) {
        return new Setting(name, false, value, min, max);
    }

    public static Setting bool(String name, boolean value) {
        return new Setting(name, true, value ? 1 : 0, 0, 1);
    }

    public boolean on() {
        return value > 0.5;
    }

    public double num() {
        return value;
    }

    public void toggle() {
        value = on() ? 0 : 1;
    }
}
