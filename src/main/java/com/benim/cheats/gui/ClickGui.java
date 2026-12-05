package com.benim.cheats.gui;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.ModuleManager;
import com.benim.cheats.module.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ClickGui extends Screen {
    private static final int PW = 110;
    private static final int HEADER = 16;
    private static final int ROW = 14;
    private static final int SROW = 12;

    private record Entry(int x, int y, int w, int h, Module module, Setting setting) {
        boolean contains(double mx, double my) {
            return mx >= x && mx < x + w && my >= y && my < y + h;
        }
    }

    private final Set<Module> expanded = new HashSet<>();
    private final List<Entry> entries = new ArrayList<>();
    private Entry dragging;

    public ClickGui() {
        super(Component.literal("Cheats"));
    }

    private void layout() {
        entries.clear();
        int i = 0;
        for (Category c : Category.values()) {
            int x = 12 + i++ * (PW + 8);
            int y = 12 + HEADER;
            for (Module m : ModuleManager.byCategory(c)) {
                entries.add(new Entry(x, y, PW, ROW, m, null));
                y += ROW;
                if (expanded.contains(m)) {
                    for (Setting s : m.settings) {
                        entries.add(new Entry(x, y, PW, SROW, m, s));
                        y += SROW;
                    }
                }
            }
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
        layout();
        Font font = Minecraft.getInstance().font;
        g.fill(0, 0, width, height, 0x90000000);

        int i = 0;
        for (Category c : Category.values()) {
            int x = 12 + i++ * (PW + 8);
            g.fill(x, 12, x + PW, 12 + HEADER, 0xFF1B5E20);
            g.text(font, c.label, x + 4, 12 + 4, 0xFFFFFFFF);
        }

        for (Entry e : entries) {
            if (e.setting == null) {
                int bg = e.module.isEnabled() ? 0xFF2E7D32 : (e.contains(mx, my) ? 0xFF3A3A3A : 0xFF222222);
                g.fill(e.x, e.y, e.x + e.w, e.y + e.h, bg);
                String arrow = e.module.settings.isEmpty() ? "" : (expanded.contains(e.module) ? " -" : " +");
                g.text(font, e.module.name + arrow, e.x + 4, e.y + 3, 0xFFFFFFFF);
            } else {
                Setting s = e.setting;
                g.fill(e.x, e.y, e.x + e.w, e.y + e.h, 0xFF141414);
                if (s.bool) {
                    if (s.on()) g.fill(e.x, e.y, e.x + e.w, e.y + e.h, 0xFF2E5E32);
                    g.text(font, s.name + (s.on() ? ": açık" : ": kapalı"), e.x + 6, e.y + 2, 0xFFE0E0E0);
                } else {
                    double t = (s.value - s.min) / (s.max - s.min);
                    g.fill(e.x, e.y, e.x + (int) (e.w * t), e.y + e.h, 0xFF37505A);
                    g.text(font, String.format("%s: %.1f", s.name, s.value), e.x + 6, e.y + 2, 0xFFE0E0E0);
                }
            }
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        layout();
        for (Entry e : entries) {
            if (!e.contains(event.x(), event.y())) continue;
            if (e.setting == null) {
                if (event.button() == 0) {
                    e.module.toggle();
                } else if (event.button() == 1 && !e.module.settings.isEmpty()) {
                    if (!expanded.remove(e.module)) expanded.add(e.module);
                }
            } else if (e.setting.bool) {
                e.setting.toggle();
            } else {
                dragging = e;
                applySlider(e, event.x());
            }
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        if (dragging != null) {
            applySlider(dragging, event.x());
            return true;
        }
        return super.mouseDragged(event, dx, dy);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        dragging = null;
        return super.mouseReleased(event);
    }

    private static void applySlider(Entry e, double mx) {
        Setting s = e.setting;
        double t = Math.max(0, Math.min(1, (mx - e.x) / e.w));
        double v = s.min + t * (s.max - s.min);
        s.value = Math.round(v * 10.0) / 10.0;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
