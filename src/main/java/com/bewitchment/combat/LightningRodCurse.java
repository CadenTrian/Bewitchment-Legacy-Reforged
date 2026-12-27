package com.bewitchment.combat;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;

public final class LightningRodCurse {
    public static void strike(Player player) {
        if (!(player.level instanceof ServerLevel level)
                || !level.isRainingAt(player.blockPosition()) || !player.isInWaterOrRain()) return;
        var bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.moveTo(player.getX(), player.getY(), player.getZ());
            bolt.setVisualOnly(true);
            level.addFreshEntity(bolt);
        }
        // The legacy direct hit is independent of whether the visual entity was accepted.
        player.hurt(DamageSource.LIGHTNING_BOLT, 3);
    }
    private LightningRodCurse() {}
}
