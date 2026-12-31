package com.bewitchment.potion;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BlockEvent;

import java.util.List;

import javax.annotation.Nullable;

public final class HarvestEffect extends TerrainBrewEffect {
    public HarvestEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xff7f00);
    }

    public static ItemStack harvestTool(int amplifier) {
        ItemStack tool = new ItemStack(Items.WOODEN_HOE);
        int fortune = HarvestRules.fortune(amplifier);
        if (fortune > 0) tool.enchant(Enchantments.BLOCK_FORTUNE, fortune);
        return tool;
    }

    @Override
    protected void affectLiving(
            LivingEntity target, int amplifier) {} // Terrain only, as in legacy.

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        Player actor = BrewTerrain.actor(world, owner);
        if (!BrewTerrain.allowed(world, actor)) return 0;
        return BrewTerrain.clear(
                world,
                center,
                amplifier,
                new BrewTerrain.Terrain() {
                    public boolean loaded(BlockPos pos) {
                        return LoadedChunks.at(world, pos);
                    }

                    public boolean insideBorder(BlockPos pos) {
                        return world.getWorldBorder().isWithinBounds(pos);
                    }

                    public boolean eligible(BlockPos pos) {
                        return HarvestRules.kind(world.getBlockState(pos))
                                != HarvestRules.Kind.NONE;
                    }

                    public boolean mayEdit(BlockPos pos) {
                        return BrewTerrain.editable(world, actor, pos);
                    }

                    public boolean clear(BlockPos pos) {
                        BlockState before = world.getBlockState(pos);
                        return HarvestRules.harvest(
                                before,
                                amplifier,
                                world.random,
                                new HarvestRules.Target() {
                                    public boolean permitted(BlockState expected) {
                                        return !MinecraftForge.EVENT_BUS.post(
                                                new BlockEvent.BreakEvent(
                                                        world, pos, expected, actor));
                                    }

                                    public boolean unchanged(BlockState expected) {
                                        return LoadedChunks.at(world, pos)
                                                && insideBorder(pos)
                                                && mayEdit(pos)
                                                && world.getBlockState(pos).equals(expected);
                                    }

                                    public List<ItemStack> loot(BlockState expected, int fortune) {
                                        return Block.getDrops(
                                                expected,
                                                world,
                                                pos,
                                                null,
                                                actor,
                                                harvestTool(fortune));
                                    }

                                    public boolean replace(
                                            BlockState expected, BlockState replacement) {
                                        return unchanged(expected)
                                                && world.setBlock(pos, replacement, 3);
                                    }

                                    public void drop(ItemStack stack) {
                                        Block.popResource(world, pos, stack);
                                    }
                                });
                    }
                });
    }
}
