package com.bewitchment.potion;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class HellworldEffect extends TerrainBrewEffect {
    public HellworldEffect() {
        super(MobEffectCategory.HARMFUL, 0xd20202);
    }

    private static boolean candidate(Mob source, ServerLevel world) {
        boolean exact =
                source.getType() == EntityType.WOLF
                        || source.getType() == com.bewitchment.registry.ModCreatures.SNAKE.get();
        return source.level() == world
                && HellworldRules.conversionCandidate(
                        source.isAlive(),
                        exact,
                        source.isBaby(),
                        source instanceof net.minecraft.world.entity.TamableAnimal
                                && ((net.minecraft.world.entity.TamableAnimal) source).isTame(),
                        source.isPassenger(),
                        source.isVehicle(),
                        source.isLeashed(),
                        world.getDifficulty() == net.minecraft.world.Difficulty.PEACEFUL);
    }

    private static boolean safe(ServerLevel world, Mob source, Mob destination) {
        net.minecraft.world.phys.AABB box = destination.getBoundingBox();
        return candidate(source, world)
                && destination.level() == world
                && destination.isAlive()
                && box.minY >= world.getMinBuildHeight()
                && box.maxY <= world.getMaxBuildHeight()
                && LoadedChunks.cover(world,
                        BlockPos.containing(box.minX, box.minY, box.minZ),
                        BlockPos.containing(box.maxX, box.maxY, box.maxZ))
                && world.getWorldBorder().isWithinBounds(box)
                && world.noCollision(source, box)
                && !world.containsAnyLiquid(box);
    }

    @Override
    protected void affectLiving(LivingEntity original, int amplifier) {
        ServerLevel world = (ServerLevel) original.level();
        LivingEntity affected = original;
        if (original instanceof Mob && candidate((Mob) original, world)) {
            Mob source = (Mob) original;
            EntityType<? extends Mob> type =
                    source.getType() == EntityType.WOLF
                            ? com.bewitchment.registry.ModCreatures.HELLHOUND.get()
                            : com.bewitchment.registry.ModCreatures.FEUERWURM.get();
            Mob destination = type.create(world);
            if (destination != null) {
                boolean converted =
                        BlightRules.convert(
                                source.getUUID(),
                                () -> {
                                    if (!net.minecraftforge.event.ForgeEventFactory
                                                    .canLivingConvert(source, type, timer -> {})
                                            || !candidate(source, world)) return false;
                                    destination.moveTo(
                                            source.getX(),
                                            source.getY(),
                                            source.getZ(),
                                            source.getYRot(),
                                            source.getXRot());
                                    if (!safe(world, source, destination)) return false;
                                    destination.finalizeSpawn(
                                            world,
                                            world.getCurrentDifficultyAt(
                                                    destination.blockPosition()),
                                            MobSpawnType.CONVERSION,
                                            null,
                                            null);
                                    if (!safe(world, source, destination)) return false;
                                    destination.setNoAi(source.isNoAi());
                                    destination.setInvulnerable(source.isInvulnerable());
                                    destination.setCustomName(source.getCustomName());
                                    destination.setCustomNameVisible(source.isCustomNameVisible());
                                    if (source.isPersistenceRequired())
                                        destination.setPersistenceRequired();
                                    destination.setHealth(
                                            Math.min(
                                                    destination.getMaxHealth(),
                                                    source.getHealth()));
                                    return safe(world, source, destination)
                                            && world.addFreshEntity(destination);
                                },
                                source::discard);
                if (converted) {
                    net.minecraftforge.event.ForgeEventFactory.onLivingConvert(source, destination);
                    affected = destination;
                }
            }
        }
        if (affected.isAlive()) affected.setSecondsOnFire(HellworldRules.FIRE_SECONDS);
    }

    private static HellworldWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, HellworldWork.ID, HellworldWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, HellworldEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        BrewTerrain.tick(
                event,
                HellworldEffect::work,
                (world, actor, pos, selected) -> {
                    if (!BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos),
                            after =
                                    HellworldRules.replacement(
                                            before,
                                            selected,
                                            before.is(BlockTags.LOGS),
                                            before.is(net.minecraftforge.common.Tags.Blocks.ORES),
                                            ForgeRegistries.BLOCKS::getValue);
                    if (after != null
                            && !after.equals(before)
                            && !BrewTerrain.replace(world, actor, pos, before, after)) return;
                    if (world.random.nextInt(5) != 0 || !BrewTerrain.editable(world, actor, pos))
                        return;
                    BlockPos above = pos.above();
                    if (!BrewTerrain.editable(world, actor, above)) return;
                    BlockState top = world.getBlockState(above);
                    if (!top.isAir()) return;
                    BrewTerrain.replace(
                            world,
                            actor,
                            above,
                            top,
                            Blocks.FIRE.defaultBlockState(),
                            () ->
                                    BrewTerrain.editable(world, actor, pos)
                                            && LoadedChunks.cover(world,
                                                    above.offset(-1, -1, -1),
                                                    above.offset(1, 1, 1)));
                });
    }
}
