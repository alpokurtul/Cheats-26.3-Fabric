package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;

public class Flight extends Module {
    private final Setting speed = add(Setting.num("Hız", 1.0, 0.1, 5.0));

    public Flight() {
        super("Flight", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        MoveUtil.fly(mc.player, speed.num(), mc.player.getYRot(1.0f));
    }
}
