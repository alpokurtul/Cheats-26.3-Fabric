package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Items;

public class AutoShield extends Module {
    private final Setting range = add(Setting.num("Menzil", 5.0, 2.0, 8.0));
    private boolean forced;

    public AutoShield() {
        super("AutoShield", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.screen != null) return;
        boolean shield = mc.player.getMainHandItem().getItem() == Items.SHIELD
                || mc.player.getOffhandItem().getItem() == Items.SHIELD;
        boolean threat = false;
        if (shield) {
            double r = range.num() * range.num();
            for (Entity e : mc.level.entitiesForRendering()) {
                if (e instanceof Monster && e.isAlive() && mc.player.distanceToSqr(e) <= r) {
                    threat = true;
                    break;
                }
            }
        }
        if (threat) {
            mc.options.keyUse.setDown(true);
            forced = true;
        } else if (forced) {
            mc.options.keyUse.setDown(false);
            forced = false;
        }
    }

    @Override
    protected void onDisable() {
        if (forced) mc.options.keyUse.setDown(false);
        forced = false;
    }
}
