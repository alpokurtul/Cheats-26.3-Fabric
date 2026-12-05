package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.world.phys.Vec3;

public class Jesus extends Module {
    public Jesus() {
        super("Jesus", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.options.keyShift.isDown()) return;
        if (mc.player.isInWater() || mc.player.isInLava()) {
            Vec3 v = mc.player.getDeltaMovement();
            mc.player.setDeltaMovement(v.x, Math.max(v.y, 0.11), v.z);
            mc.player.fallDistance = 0;
        }
    }
}
