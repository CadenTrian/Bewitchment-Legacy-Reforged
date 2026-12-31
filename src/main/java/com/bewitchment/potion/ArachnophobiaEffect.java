package com.bewitchment.potion;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.eventbus.api.Event;

import java.util.*;

import javax.annotation.Nullable;

public final class ArachnophobiaEffect extends TerrainBrewEffect {
    private static final Map<ServerLevel, ArachnophobiaRules.Budget> BUDGETS = new WeakHashMap<>();

    public ArachnophobiaEffect() {
        super(MobEffectCategory.HARMFUL, 0xc0c0c0);
    }

    private static boolean targetAllowed(ServerLevel world, LivingEntity target) {
        return target.level == world
                && target.isAlive()
                && world.getDifficulty() != Difficulty.PEACEFUL
                && !(target instanceof Player
                        && (((Player) target).isCreative() || target.isSpectator()));
    }

    private static boolean safe(ServerLevel world, Spider spider) {
        AABB box = spider.getBoundingBox();
        return box.minY >= world.getMinBuildHeight()
                && box.maxY <= world.getMaxBuildHeight()
                && LoadedChunks.cover(world,
                        new BlockPos(box.minX, box.minY, box.minZ),
                        new BlockPos(box.maxX, box.maxY, box.maxZ))
                && world.getWorldBorder().isWithinBounds(box)
                && world.noCollision(spider)
                && !world.containsAnyLiquid(box);
    }

    private static boolean locate(ServerLevel world, Spider spider, LivingEntity target) {
        int x = Mth.floor(target.getX()) + world.random.nextInt(24) - 12;
        int z = Mth.floor(target.getZ()) + world.random.nextInt(24) - 12;
        int y = Math.min(world.getMaxBuildHeight() - 1, Mth.floor(target.getY()));
        for (int step = 0;
                step <= ArachnophobiaRules.DESCENT && y - step > world.getMinBuildHeight();
                step++) {
            BlockPos feet = new BlockPos(x, y - step, z), floor = feet.below();
            if (!LoadedChunks.at(world, floor) || !world.getWorldBorder().isWithinBounds(feet))
                return false;
            if (world.getBlockState(floor).isFaceSturdy(world, floor, Direction.UP)) {
                spider.moveTo(x + .5, y - step, z + .5, world.random.nextFloat() * 360F, 0);
                return safe(world, spider);
            }
        }
        return false;
    }

    @Override
    protected void affectLiving(LivingEntity target, int amplifier) {
        ServerLevel world = (ServerLevel) target.level;
        if (!targetAllowed(world, target)) return;
        ArachnophobiaRules.guarded(
                target.getUUID(),
                () -> {
                    ArachnophobiaRules.Budget budget =
                            BUDGETS.computeIfAbsent(world, w -> new ArachnophobiaRules.Budget());
                    for (int i = 0;
                            i < ArachnophobiaRules.count(amplifier)
                                    && targetAllowed(world, target)
                                    && budget.mob(world.getGameTime());
                            i++) {
                        Spider spider =
                                world.random.nextBoolean()
                                        ? EntityType.SPIDER.create(world)
                                        : EntityType.CAVE_SPIDER.create(world);
                        if (spider == null) continue;
                        for (int attempt = 0;
                                attempt < ArachnophobiaRules.ATTEMPTS
                                        && budget.position(world.getGameTime());
                                attempt++) {
                            if (!locate(world, spider, target)) continue;
                            ArachnophobiaRules.spawn(
                                    new ArachnophobiaRules.SpawnSteps() {
                                        public boolean valid() {
                                            return targetAllowed(world, target)
                                                    && spider.isAlive()
                                                    && spider.level == world
                                                    && safe(world, spider);
                                        }

                                        public boolean permitted() {
                                            return ForgeEventFactory.canEntitySpawn(
                                                            spider,
                                                            world,
                                                            spider.getX(),
                                                            spider.getY(),
                                                            spider.getZ(),
                                                            null,
                                                            MobSpawnType.MOB_SUMMONED)
                                                    != Event.Result.DENY;
                                        }

                                        public boolean special() {
                                            return ForgeEventFactory.doSpecialSpawn(
                                                    spider,
                                                    (net.minecraft.world.level.LevelAccessor) world,
                                                    (float) spider.getX(),
                                                    (float) spider.getY(),
                                                    (float) spider.getZ(),
                                                    null,
                                                    MobSpawnType.MOB_SUMMONED);
                                        }

                                        public void initialize() {
                                            spider.finalizeSpawn(
                                                    world,
                                                    world.getCurrentDifficultyAt(
                                                            spider.blockPosition()),
                                                    MobSpawnType.MOB_SUMMONED,
                                                    null,
                                                    null);
                                        }

                                        public boolean insert() {
                                            spider.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.DAMAGE_RESISTANCE,
                                                            ArachnophobiaRules.BUFF_TICKS,
                                                            2));
                                            spider.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.REGENERATION,
                                                            ArachnophobiaRules.BUFF_TICKS,
                                                            1));
                                            spider.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.DAMAGE_BOOST,
                                                            ArachnophobiaRules.BUFF_TICKS));
                                            spider.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.MOVEMENT_SPEED,
                                                            ArachnophobiaRules.BUFF_TICKS));
                                            spider.setTarget(target);
                                            return valid() && world.addFreshEntity(spider);
                                        }
                                    });
                            // Denied insertion is terminal; do not repeat callbacks at another
                            // position.
                            break;
                        }
                    }
                });
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        Player actor = BrewTerrain.actor(world, owner);
        if (!BrewTerrain.allowed(world, actor)) return 0;
        return BrewTerrain.clear(
                world,
                center,
                amplifier,
                new BrewTerrain.Terrain() {
                    public boolean loaded(BlockPos p) {
                        return LoadedChunks.at(world, p);
                    }

                    public boolean insideBorder(BlockPos p) {
                        return world.getWorldBorder().isWithinBounds(p);
                    }

                    public boolean eligible(BlockPos p) {
                        return ArachnophobiaRules.webCandidate(world.getBlockState(p));
                    }

                    public boolean mayEdit(BlockPos p) {
                        return BrewTerrain.editable(world, actor, p);
                    }

                    public boolean clear(BlockPos p) {
                        BlockState before = world.getBlockState(p);
                        return eligible(p)
                                && BrewTerrain.replace(
                                        world, actor, p, before, Blocks.COBWEB.defaultBlockState());
                    }
                });
    }
}
