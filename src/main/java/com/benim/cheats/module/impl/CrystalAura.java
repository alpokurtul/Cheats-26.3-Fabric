package com.benim.cheats.module.impl;

import com.benim.cheats.module.Category;
import com.benim.cheats.module.Module;
import com.benim.cheats.module.MoveUtil;
import com.benim.cheats.module.Setting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class CrystalAura extends Module {
    private final Setting range = add(Setting.num("Menzil", 4.5, 2.0, 6.0));
    private final Setting delay = add(Setting.num("Gecikme", 2, 1, 10));
    private int timer;

    public CrystalAura() {
        super("CrystalAura", Category.COMBAT);
    }

    @Override
    public void onTick() {
        if (mc.screen != null || mc.gameMode == null) return;
        if (++timer < (int) delay.num()) return;
        timer = 0;

        Player me = mc.player;
        Player target = null;
        double best = 100.0;
        for (Player o : mc.level.players()) {
            if (o == me || !o.isAlive()) continue;
            double d = me.distanceToSqr(o);
            if (d < best) {
                best = d;
                target = o;
            }
        }
        if (target == null) return;

        double r = range.num();
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e instanceof EndCrystal && me.distanceTo(e) <= r && e.distanceTo(target) <= 6.0f) {
                mc.gameMode.attack(me, e);
                me.swing(InteractionHand.MAIN_HAND);
                return;
            }
        }

        InteractionHand hand = InteractionHand.MAIN_HAND;
        if (me.getOffhandItem().getItem() == Items.END_CRYSTAL) {
            hand = InteractionHand.OFF_HAND;
        } else if (me.getMainHandItem().getItem() != Items.END_CRYSTAL) {
            int slot = -1;
            for (int i = 0; i < 9; i++) {
                if (me.getInventory().getItem(i).getItem() == Items.END_CRYSTAL) {
                    slot = i;
                    break;
                }
            }
            if (slot < 0) return;
            me.getInventory().setSelectedSlot(slot);
        }

        BlockPos tp = target.blockPosition();
        BlockPos bestPos = null;
        double bestDist = Double.MAX_VALUE;
        Vec3 eye = me.getEyePosition();
        for (int x = -3; x <= 3; x++) {
            for (int y = -2; y <= 0; y++) {
                for (int z = -3; z <= 3; z++) {
                    BlockPos p = tp.offset(x, y, z);
                    Block b = mc.level.getBlockState(p).getBlock();
                    if (b != Blocks.OBSIDIAN && b != Blocks.BEDROCK) continue;
                    if (!mc.level.getBlockState(p.above()).isAir() || !mc.level.getBlockState(p.above(2)).isAir()) continue;
                    Vec3 c = new Vec3(p.getX() + 0.5, p.getY() + 1.0, p.getZ() + 0.5);
                    if (eye.distanceTo(c) > r) continue;
                    double d = c.distanceToSqr(target.position());
                    if (d < bestDist) {
                        bestDist = d;
                        bestPos = p;
                    }
                }
            }
        }
        if (bestPos == null) return;

        Vec3 hitVec = new Vec3(bestPos.getX() + 0.5, bestPos.getY() + 1.0, bestPos.getZ() + 0.5);
        mc.gameMode.useItemOn(mc.player, hand, new BlockHitResult(hitVec, Direction.UP, bestPos, false));
        me.swing(hand);
    }
}
