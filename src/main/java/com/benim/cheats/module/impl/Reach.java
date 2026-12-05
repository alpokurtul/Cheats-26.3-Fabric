package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** Uzaktan blok kırma / vurma menzili. */
public class Reach extends Module {
    private final Setting block = add(Setting.num("Blok", 6.0, 4.5, 20.0));
    private final Setting entity = add(Setting.num("Varlık", 4.0, 3.0, 8.0));

    public Reach() {
        super("Reach", Category.WORLD);
    }

    @Override
    public void onTick() {
        set(block.num(), entity.num());
    }

    @Override
    protected void onDisable() {
        set(4.5, 3.0);
    }

    private void set(double b, double e) {
        if (mc.player == null) return;
        AttributeInstance bi = mc.player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE);
        AttributeInstance ei = mc.player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (bi != null && bi.getBaseValue() != b) bi.setBaseValue(b);
        if (ei != null && ei.getBaseValue() != e) ei.setBaseValue(e);
    }
}
