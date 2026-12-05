package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

public class BoatFly extends Module {
    private final Setting speed = add(Setting.num("Hız", 1.0, 0.1, 5.0));

    public BoatFly() {
        super("BoatFly", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        Entity v = mc.player.getVehicle();
        if (v instanceof AbstractBoat) {
            MoveUtil.fly(v, speed.num(), mc.player.getYRot(1.0f));
        }
    }
}
