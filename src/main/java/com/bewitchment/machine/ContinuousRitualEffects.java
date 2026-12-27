package com.bewitchment.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

/** Legacy continuous effects, invoked only while the caster, rings and payment remain valid. */
public final class ContinuousRitualEffects {
    public static long acceleratedTime(long time) {
        return time > Long.MAX_VALUE - 5 ? Long.MAX_VALUE : time + 5;
    }

    public static boolean perceptionDue(long gameTime) {
        return Math.floorMod(gameTime, 100L) == 0;
    }

    public static AABB perceptionBounds(BlockPos center) {
        return new AABB(center).inflate(20);
    }

    static MobEffectInstance revealed() {
        return new MobEffectInstance(MobEffects.GLOWING, 110, 0, false, false);
    }

    static void reveal(LivingEntity entity) {
        entity.removeEffect(MobEffects.INVISIBILITY);
        entity.addEffect(revealed());
    }

    public static void tick(RitualEffect effect, ServerLevel world, BlockPos center) {
        if (effect == RitualEffect.SANDS_OF_TIME) {
            world.setDayTime(acceleratedTime(world.getDayTime()));
        } else if (effect == RitualEffect.PERCEPTION && perceptionDue(world.getGameTime())) {
            for (LivingEntity entity :
                    world.getEntitiesOfClass(LivingEntity.class, perceptionBounds(center)))
                reveal(entity);
        }
    }

    private ContinuousRitualEffects() {}
}
