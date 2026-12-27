package com.bewitchment.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;

import java.util.List;

/**
 * Plan bodies before taking the offerings. A wave succeeds when at least one body enters the level.
 */
record RitualSummons(RitualEffect effect, List<Mob> bodies, String failure) {
    static RitualSummons plan(RitualEffect effect, ServerLevel world, BlockPos pos) {
        if (effect.conjuration()) {
            Mob mob = RitualConjuration.prepare(effect, world, pos);
            return new RitualSummons(
                    effect, mob == null ? List.of() : List.of(mob), "conjuration_failed");
        }
        return switch (effect) {
            case LESSER_HELLMOUTH ->
                    new RitualSummons(
                            effect, LesserHellmouth.prepare(world, pos), "hellmouth_failed");
            case HELLMOUTH ->
                    new RitualSummons(effect, Hellmouth.prepare(world, pos), "hellmouth_failed");
            case GREATER_HELLMOUTH ->
                    new RitualSummons(
                            effect, GreaterHellmouth.prepare(world, pos), "hellmouth_failed");
            case CALL_OF_THE_WILD ->
                    new RitualSummons(effect, CallOfTheWild.prepare(world, pos), "wild_failed");
            case SPIRITUAL_RIFT ->
                    new RitualSummons(effect, SpiritualRift.prepare(world, pos), "rift_failed");
            case WEDNESDAY ->
                    new RitualSummons(
                            effect, WednesdayRitual.prepare(world, pos), "wednesday_failed");
            default -> null;
        };
    }

    boolean spawn(ServerLevel world, BlockPos pos) {
        if (bodies.isEmpty()) return false;
        if (effect.conjuration()) return RitualConjuration.spawn(effect, world, pos, bodies.get(0));
        return switch (effect) {
            case LESSER_HELLMOUTH -> LesserHellmouth.spawn(world, bodies) > 0;
            case HELLMOUTH -> Hellmouth.spawn(world, bodies) > 0;
            case GREATER_HELLMOUTH -> GreaterHellmouth.spawn(world, bodies) > 0;
            case CALL_OF_THE_WILD -> CallOfTheWild.spawn(world, bodies) > 0;
            case SPIRITUAL_RIFT -> SpiritualRift.spawn(world, bodies) > 0;
            case WEDNESDAY -> WednesdayRitual.spawn(world, bodies) > 0;
            default -> throw new IllegalStateException("Unexpected summon " + effect);
        };
    }
}
