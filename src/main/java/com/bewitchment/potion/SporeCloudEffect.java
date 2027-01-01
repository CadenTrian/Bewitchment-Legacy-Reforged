package com.bewitchment.potion;

import com.bewitchment.Bewitchment;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class SporeCloudEffect extends TerrainBrewEffect {
    public SporeCloudEffect() {
        super(MobEffectCategory.HARMFUL, 0x7f3f7f);
    }

    private static boolean candidate(Mob source) {
        return BlightRules.conversionCandidate(
                source.isAlive(),
                source.getType() == EntityType.COW,
                source.isPassenger(),
                source.isVehicle(),
                source.isLeashed());
    }

    @Override
    protected void affectLiving(LivingEntity original, int amplifier) {
        if (!(original instanceof Cow) || !candidate((Mob) original)) return;
        Cow source = (Cow) original;
        MushroomCow mushroom = EntityType.MOOSHROOM.create(source.level());
        if (mushroom == null) return;
        boolean converted =
                BlightRules.convert(
                        source.getUUID(),
                        () -> {
                            if (!ForgeEventFactory.canLivingConvert(
                                            source, EntityType.MOOSHROOM, timer -> {})
                                    || !candidate(source)) return false;
                            mushroom.moveTo(
                                    source.getX(),
                                    source.getY(),
                                    source.getZ(),
                                    source.getYRot(),
                                    source.getXRot());
                            mushroom.setAge(source.getAge());
                            mushroom.setNoAi(source.isNoAi());
                            mushroom.setInvulnerable(source.isInvulnerable());
                            mushroom.setCustomName(source.getCustomName());
                            mushroom.setCustomNameVisible(source.isCustomNameVisible());
                            if (source.isPersistenceRequired()) mushroom.setPersistenceRequired();
                            mushroom.setHealth(
                                    Math.min(mushroom.getMaxHealth(), source.getHealth()));
                            return ((ServerLevel) source.level()).addFreshEntity(mushroom);
                        },
                        source::discard);
        if (converted) ForgeEventFactory.onLivingConvert(source, mushroom);
    }

    private static SporeCloudWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, SporeCloudWork.ID, SporeCloudWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, SporeCloudEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        BrewTerrain.tick(
                event,
                SporeCloudEffect::work,
                (world, actor, pos, selected) -> {
                    if (!selected || !BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos);
                    BrewTerrain.replace(
                            world,
                            actor,
                            pos,
                            before,
                            SporeCloudRules.replacement(
                                    before,
                                    world.random.nextBoolean(),
                                    ForgeRegistries.BLOCKS::getValue));
                });
    }
}
