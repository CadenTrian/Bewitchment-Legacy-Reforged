package com.bewitchment.machine;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.registry.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Converts only the five vanilla saplings supported by the legacy ritual. */
public final class FrenziedGrowth {
    enum Target {
        NONE,
        ELDER,
        CYPRESS,
        JUNIPER
    }

    static Target target(Block block) {
        if (block == Blocks.OAK_SAPLING || block == Blocks.BIRCH_SAPLING) return Target.ELDER;
        if (block == Blocks.SPRUCE_SAPLING || block == Blocks.JUNGLE_SAPLING) return Target.CYPRESS;
        return block == Blocks.ACACIA_SAPLING ? Target.JUNIPER : Target.NONE;
    }

    static Iterable<BlockPos> positions(BlockPos center) {
        return BlockPos.betweenClosed(center.offset(-16, -16, -16), center.offset(16, 16, 16));
    }

    public static void complete(ServerLevel world, BlockPos center, Player caster) {
        if (!caster.getAbilities().mayBuild) return;
        for (BlockPos pos : positions(center)) {
            if (world.isOutsideBuildHeight(pos)
                    || !world.getWorldBorder().isWithinBounds(pos)
                    || !LoadedChunks.at(world, pos)) continue;
            Target target = target(world.getBlockState(pos).getBlock());
            if (target == Target.NONE
                    || !world.mayInteract(caster, pos)
                    || !caster.mayUseItemAt(pos, Direction.UP, ItemStack.EMPTY)) continue;
            Block block =
                    target == Target.ELDER
                            ? ModElder.SAPLING.get()
                            : target == Target.CYPRESS
                                    ? ModCypress.SAPLING.get()
                                    : ModJuniper.SAPLING.get();
            BlockState replacement = block.defaultBlockState();
            if (replacement.canSurvive(world, pos)) world.setBlock(pos, replacement, 3);
        }
    }

    private FrenziedGrowth() {}
}
