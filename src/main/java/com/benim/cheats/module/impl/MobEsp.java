package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;

/** Duvar arkasından görünen parlama. Ekstra çizim yapmaz, oyunun kendi glow çizimini kullanır. */
public class MobEsp extends Module {
    private final Setting range = add(Setting.num("Menzil", 64, 8, 128));

    public MobEsp() {
        super("MobESP", Category.RENDER);
    }

    /** EntityMixin tarafından çağrılır. */
    public boolean shouldGlow(Entity e) {
        if (!isEnabled() || !(e instanceof LivingEntity) || e instanceof ArmorStand) return false;
        if (mc.player == null || e == mc.player) return false;
        double r = range.num();
        return mc.player.distanceToSqr(e) <= r * r;
    }
}
