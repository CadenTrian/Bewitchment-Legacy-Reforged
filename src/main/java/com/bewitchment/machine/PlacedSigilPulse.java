package com.bewitchment.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;

/** One loaded tick of a placed sigil. Its block adapter owns persistence and removal. */
public final class PlacedSigilPulse {
    public static PlacedSigilData.Step tick(PlacedSigilData data, ServerLevel level, BlockPos pos) {
        var step = data.advance();
        if (step == PlacedSigilData.Step.PULSE && SigilEffects.supported(data.targets.kind())) {
            // Advance first, so every eligible entity shares this pulse rather than competing for a cooldown.
            for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, PlacedSigilData.area(pos),
                    entity -> entity.isAlive() && !entity.isSpectator() && data.targets.targets(entity.getUUID())))
                SigilEffects.apply(data.targets.kind(), entity);
        }
        return step;
    }
    private PlacedSigilPulse() {}
}
