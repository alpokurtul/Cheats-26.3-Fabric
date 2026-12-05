package com.benim.cheats.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.world.entity.Entity;

public final class MoveUtil {
    private MoveUtil() {
    }

    /** Bakış yönüne ve tuşlara göre varlığı yerçekimsiz hareket ettirir. */
    public static void fly(Entity e, double speed, float yawDegrees) {
        Options o = Minecraft.getInstance().options;
        double f = (o.keyUp.isDown() ? 1 : 0) - (o.keyDown.isDown() ? 1 : 0);
        double s = (o.keyRight.isDown() ? 1 : 0) - (o.keyLeft.isDown() ? 1 : 0);
        double len = Math.hypot(f, s);
        if (len > 1) {
            f /= len;
            s /= len;
        }
        double yaw = Math.toRadians(yawDegrees);
        double sin = Math.sin(yaw);
        double cos = Math.cos(yaw);
        double dx = (-sin * f - cos * s) * speed;
        double dz = (cos * f - sin * s) * speed;
        double dy = (o.keyJump.isDown() ? 1 : 0) - (o.keyShift.isDown() ? 1 : 0);
        e.setDeltaMovement(dx, dy * speed, dz);
        e.fallDistance = 0;
    }
}
