package com.bewitchment.potion;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.UUID;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class FertilityEffect extends TerrainBrewEffect {
    public FertilityEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x40c000);
    }

    public static boolean readyAnimal(boolean alive, int age, boolean canFallInLove) {
        return alive && age == 0 && canFallInLove;
    }

    public static boolean eligible(BlockState state) {
        return state.getBlock() instanceof BonemealableBlock && !state.hasBlockEntity();
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        if (target instanceof Animal) {
            Animal animal = (Animal) target;
            if (readyAnimal(animal.isAlive(), animal.getAge(), animal.canFallInLove()))
                animal.setInLove(null);
        }
    }

    private static FertilityWork work(ServerLevel world) {
        return FertilityWork.get(world);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        Player actor = BrewTerrain.actor(world, owner);
        if (!BrewTerrain.allowed(world, actor)) return 0;
        return work(world)
                        .enqueue(
                                center, amplifier, owner instanceof Player ? owner.getUUID() : null)
                ? 1
                : 0;
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel)) return;
        ServerLevel world = (ServerLevel) event.level;
        var pending = work(world);
        if (pending.pending() == 0) return;
        pending.tick(
                new FertilityWork.Visitor() {
                    private Player actor;

                    public boolean allowed(UUID owner) {
                        actor = BrewTerrain.resolve(world, owner);
                        return BrewTerrain.allowed(world, actor);
                    }

                    public boolean visit(BlockPos pos) {
                        if (!LoadedChunks.at(world, pos) || !world.getWorldBorder().isWithinBounds(pos))
                            return false;
                        BlockState before = world.getBlockState(pos);
                        if (!eligible(before) || !BrewTerrain.editable(world, actor, pos))
                            return false;
                        // Growth can spread beyond its source. Require nearby chunks to be present
                        // first.
                        if (!LoadedChunks.around(world, pos, 16)) return false;
                        BonemealableBlock growable = (BonemealableBlock) before.getBlock();
                        return FertilityGrowth.apply(
                                new FertilityGrowth.Target() {
                                    public boolean canGrow() {
                                        return growable.isValidBonemealTarget(
                                                world, pos, before, false);
                                    }

                                    public int event() {
                                        return ForgeEventFactory.onApplyBonemeal(
                                                actor,
                                                world,
                                                pos,
                                                before,
                                                new ItemStack(Items.BONE_MEAL));
                                    }

                                    public boolean unchanged() {
                                        return BrewTerrain.editable(world, actor, pos)
                                                && world.getBlockState(pos).equals(before)
                                                && LoadedChunks.around(world, pos, 16);
                                    }

                                    public void grow() {
                                        growable.performBonemeal(world, world.random, pos, before);
                                    }
                                });
                    }
                });
    }
}
