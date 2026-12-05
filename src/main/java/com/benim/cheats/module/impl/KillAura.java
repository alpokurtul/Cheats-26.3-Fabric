package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class KillAura extends Module {
    private final Setting range = add(Setting.num("Menzil", 4.2, 2.0, 6.0));
    private final Setting players = add(Setting.bool("Oyuncular", true));
    private final Setting mobs = add(Setting.bool("Moblar", true));
    private final Setting crit = add(Setting.bool("Critical", true));

    public KillAura() {
        super("KillAura", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.screen != null || mc.gameMode == null) return;
        LocalPlayer p = mc.player;

        LivingEntity target = null;
        double best = range.num() * range.num();
        for (Entity e : mc.level.entitiesForRendering()) {
            if (!(e instanceof LivingEntity le) || e == p || !le.isAlive() || le.isInvulnerable()) continue;
            boolean ok = (le instanceof Player && players.on()) || (le instanceof Monster && mobs.on());
            if (!ok) continue;
            double d = p.distanceToSqr(le);
            if (d <= best) {
                best = d;
                target = le;
            }
        }
        if (target == null) return;

        if (p.getAttackStrengthScale(0.5f) < 1.0f) return;

        if (crit.on() && !p.isInWater() && !p.isPassenger()) {
            if (p.onGround()) {
                Vec3 v = p.getDeltaMovement();
                p.setDeltaMovement(v.x, 0.42, v.z);
                return;
            }
            if (p.fallDistance <= 0.0 || p.getDeltaMovement().y >= 0) return;
        }

        face(p, target);
        mc.gameMode.attack(p, target);
        p.swing(InteractionHand.MAIN_HAND);
    }

    private static void face(LocalPlayer p, Entity t) {
        Vec3 d = t.getEyePosition().subtract(p.getEyePosition());
        double h = Math.hypot(d.x, d.z);
        p.setYRot((float) (Math.toDegrees(Math.atan2(d.z, d.x)) - 90.0));
        p.setXRot((float) -Math.toDegrees(Math.atan2(d.y, h)));
    }
}
