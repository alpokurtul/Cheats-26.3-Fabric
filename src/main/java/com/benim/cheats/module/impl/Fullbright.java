package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class Fullbright extends Module {
    private int timer;

    public Fullbright() {
        super("Fullbright", Category.RENDER);
    }

    @Override
    public void onTick() {
        if (timer-- > 0) return;
        timer = 100;
        mc.player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false, false));
    }

    @Override
    protected void onDisable() {
        timer = 0;
        if (mc.player != null) mc.player.removeEffect(MobEffects.NIGHT_VISION);
    }
}
