package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.block.GlyphBlock;
import com.bewitchment.registry.ModRituals;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;

/** Instant drawing transaction. The focal glyph owns interaction and messages. */
public final class RitualDrawingExecution {
    public enum Result {
        DENIED,
        INGREDIENTS,
        CIRCLE,
        CHALK,
        POWER,
        DRAWING_FAILED,
        FINISHED
    }

    public static Result execute(
            RitualRecipe recipe,
            RitualInventory offerings,
            ServerLevel level,
            BlockPos center,
            Player player) {
        if (!recipe.effect.instant()) return Result.DENIED;
        if (player.level() != level
                || !player.isAlive()
                || player.isSpectator()
                || !player.getAbilities().mayBuild
                || !level.mayInteract(player, center)
                || RitualInhibition.blocked(player)) return Result.DENIED;
        var inputs = new SimpleContainer(10);
        for (int i = 0; i < 10; i++) inputs.setItem(i, offerings.getStackInSlot(i));
        if (!recipe.matches(inputs, level)) return Result.INGREDIENTS;
        for (int ring = 0; ring < 3; ring++) {
            int required = recipe.circleType(ring);
            if (required != -1
                    && !RitualCircle.matches(
                            ring,
                            center,
                            pos ->
                                    LoadedChunks.at(level, pos)
                                            && level.getBlockState(pos).is(ModRituals.GLYPH.get())
                                            && RitualCircle.accepts(
                                                    required,
                                                    level.getBlockState(pos)
                                                            .getValue(GlyphBlock.TYPE))))
                return Result.CIRCLE;
        }
        var drawing = RitualDrawing.prepare(level, center, player, recipe.effect.drawingRing());
        if (drawing == null) return Result.CHALK;
        if (!RitualPower.pay(
                level,
                center,
                player,
                RitualPower.startingCost(
                        recipe.startingPower,
                        com.bewitchment.combat.AccessoryEffects.wearing(
                                player, com.bewitchment.item.LegacyAccessoryItem.Kind.HECATE))))
            return Result.POWER;
        // Preserve legacy payment ordering: an unexpected world-write failure spends power, but not
        // offerings/chalk.
        if (!drawing.apply()) return Result.DRAWING_FAILED;
        offerings.takeAll();
        return Result.FINISHED;
    }

    private RitualDrawingExecution() {}
}
