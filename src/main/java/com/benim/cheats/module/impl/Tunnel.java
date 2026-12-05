package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;

/** Baktığın yönde 1x2 tünel açar. */
public class Tunnel extends Module {
    private final Setting length = add(Setting.num("Uzunluk", 5, 1, 12));

    public Tunnel() {
        super("Tunnel", Category.WORLD);
    }

    @Override
    public void onTick() {
        if (mc.screen != null || mc.gameMode == null) return;
        float yaw = mc.player.getYRot(1.0f);
        Direction dir = Direction.fromYRot(yaw);
        BlockPos feet = mc.player.blockPosition();

        for (int i = 1; i <= (int) length.num(); i++) {
            for (int h = 0; h <= 1; h++) {
                BlockPos p = feet.relative(dir, i).above(h);
                if (mc.level.getBlockState(p).isAir()) continue;
                if (mc.player.getEyePosition().distanceTo(p.getCenter()) > 5.5) return;
                mc.gameMode.continueDestroyBlock(p, dir.getOpposite());
                mc.player.swing(InteractionHand.MAIN_HAND);
                return;
            }
        }
    }
}
