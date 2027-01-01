package com.bewitchment.potion;

import com.bewitchment.Bewitchment;
import com.bewitchment.registry.ModEntityTags;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class BlightEffect extends TerrainBrewEffect {
    public BlightEffect() {
        super(MobEffectCategory.HARMFUL, 0x7f4000);
    }

    private static boolean candidate(Mob source) {
        return BlightRules.conversionCandidate(
                source.isAlive(),
                source.getType() == EntityType.MOOSHROOM,
                source.isPassenger(),
                source.isVehicle(),
                source.isLeashed());
    }

    @Override
    protected void affectLiving(LivingEntity original, int amplifier) {
        LivingEntity target = original;
        if (original instanceof MushroomCow && candidate((Mob) original)) {
            MushroomCow source = (MushroomCow) original;
            Cow cow = EntityType.COW.create(source.level());
            if (cow != null) {
                boolean converted =
                        BlightRules.convert(
                                source.getUUID(),
                                () -> {
                                    if (!ForgeEventFactory.canLivingConvert(
                                                    source, EntityType.COW, timer -> {})
                                            || !candidate(source)) return false;
                                    cow.moveTo(
                                            source.getX(),
                                            source.getY(),
                                            source.getZ(),
                                            source.getYRot(),
                                            source.getXRot());
                                    cow.setAge(source.getAge());
                                    cow.setNoAi(source.isNoAi());
                                    cow.setInvulnerable(source.isInvulnerable());
                                    cow.setCustomName(source.getCustomName());
                                    cow.setCustomNameVisible(source.isCustomNameVisible());
                                    if (source.isPersistenceRequired())
                                        cow.setPersistenceRequired();
                                    cow.setHealth(Math.min(cow.getMaxHealth(), source.getHealth()));
                                    return ((ServerLevel) source.level()).addFreshEntity(cow);
                                },
                                source::discard);
                if (converted) {
                    ForgeEventFactory.onLivingConvert(source, cow);
                    target = cow;
                }
            }
        }
        if (target.isAlive()
                && BlightRules.susceptible(
                        target.getMobType(),
                        target.getType().is(ModEntityTags.DEMONS),
                        target.getType().is(ModEntityTags.SPIRITS))) {
            target.addEffect(
                    new MobEffectInstance(MobEffects.WEAKNESS, BlightRules.duration(amplifier), 1));
            target.addEffect(
                    new MobEffectInstance(
                            MobEffects.MOVEMENT_SLOWDOWN, BlightRules.duration(amplifier), 1));
        }
    }

    private static BlightWork work(ServerLevel world) {
        return SampledTerrainWork.get(world, BlightWork.ID, BlightWork::new);
    }

    @Override
    public int terrain(ServerLevel world, BlockPos center, @Nullable Entity owner, int amplifier) {
        return BrewTerrain.enqueue(world, center, owner, amplifier, BlightEffect::work);
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        BrewTerrain.tick(
                event,
                BlightEffect::work,
                (world, actor, pos, selected) -> {
                    if (!selected || !BrewTerrain.editable(world, actor, pos)) return;
                    BlockState before = world.getBlockState(pos);
                    BlightRules.apply(
                            before,
                            new BlightRules.Target() {
                                public boolean permitted() {
                                    return !MinecraftForge.EVENT_BUS.post(
                                            new BlockEvent.BreakEvent(world, pos, before, actor));
                                }

                                public boolean unchanged() {
                                    return BrewTerrain.editable(world, actor, pos)
                                            && world.getBlockState(pos).equals(before);
                                }

                                public List<ItemStack> loot() {
                                    return Block.getDrops(
                                            before, world, pos, null, actor, ItemStack.EMPTY);
                                }

                                public boolean replace(BlockState replacement) {
                                    if (!unchanged() || !world.setBlock(pos, replacement, 3))
                                        return false;
                                    if (BlightRules.action(before) == BlightRules.Action.DESTROY)
                                        world.levelEvent(2001, pos, Block.getId(before));
                                    return true;
                                }

                                public void drop(ItemStack stack) {
                                    Block.popResource(world, pos, stack);
                                }
                            });
                });
    }
}
