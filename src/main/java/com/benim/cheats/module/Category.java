package com.benim.cheats.module;

public enum Category {
    COMBAT("Savaş"),
    MOVEMENT("Hareket"),
    RENDER("Görsel"),
    WORLD("Dünya");

    public final String label;

    Category(String label) {
        this.label = label;
    }
}
