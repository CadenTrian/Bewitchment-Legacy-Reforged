package com.bewitchment.loot;

import com.bewitchment.registry.ModItems;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

/** Restored targets from the legacy athame table. Extra rolls supplement ordinary mob drops. */
public final class AthameLoot {
    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(
                net.minecraftforge.eventbus.api.EventPriority.LOWEST, AthameLoot::drops);
    }

    private static void drops(LivingDropsEvent event) {
        LivingEntity victim = event.getEntity();
        if (victim instanceof com.bewitchment.entity.SpectralCreature summon && summon.spectral())
            return;
        Entity source = event.getSource().getEntity();
        if (victim.level().isClientSide
                || !victim.level()
                        .getGameRules()
                        .getBoolean(net.minecraft.world.level.GameRules.RULE_DOMOBLOOT)
                || !event.isRecentlyHit()
                || !(source instanceof LivingEntity)
                || event.getSource().getDirectEntity() != source
                || ((LivingEntity) source).getMainHandItem().getItem() != ModItems.ATHAME.get())
            return;
        if (victim instanceof Player
                || victim instanceof Villager
                || victim instanceof Witch
                || victim instanceof AbstractIllager) add(event, ModItems.HEART.get(), 1);
        if (victim instanceof Player) {
            int count = AthameRolls.head(victim.getRandom(), event.getLootingLevel());
            if (count > 0) {
                ItemStack head = new ItemStack(Items.PLAYER_HEAD, count);
                head.getOrCreateTag()
                        .put(
                                "SkullOwner",
                                NbtUtils.writeGameProfile(
                                        new CompoundTag(), ((Player) victim).getGameProfile()));
                event.getDrops()
                        .add(
                                new ItemEntity(
                                        victim.level(),
                                        victim.getX(),
                                        victim.getY() + 0.5,
                                        victim.getZ(),
                                        head));
            }
        }
        if (source instanceof Player
                && (victim instanceof Animal
                        || victim instanceof Player
                        || victim instanceof Villager)) {
            Player player = (Player) source;
            ItemStack bottles = player.getOffhandItem();
            if (bottles.getItem() == Items.GLASS_BOTTLE) {
                ItemStack blood = new ItemStack(ModItems.BOTTLE_OF_BLOOD.get());
                if (!player.getAbilities().instabuild) bottles.shrink(1);
                if (bottles.isEmpty()) player.setItemInHand(InteractionHand.OFF_HAND, blood);
                else if (!player.getInventory().add(blood)) player.drop(blood, false);
            }
        }
        if (victim instanceof ZombifiedPiglin) {
            add(event, ModItems.SPECTRAL_DUST.get(), 3);
            add(event, ModItems.HOOF.get(), 2);
        } else if (victim instanceof Zombie) {
            head(event, Items.ZOMBIE_HEAD);
            add(event, ModItems.SPECTRAL_DUST.get(), 1);
        }
        if (victim instanceof ZombieVillager) add(event, ModItems.SPECTRAL_DUST.get(), 1);
        if (victim instanceof WitherBoss) add(event, ModItems.SPECTRAL_DUST.get(), 6);
        if (victim instanceof WitherSkeleton) {
            head(event, Items.WITHER_SKELETON_SKULL);
            add(event, ModItems.SPECTRAL_DUST.get(), 2);
        } else if (victim instanceof AbstractSkeleton) {
            head(event, Items.SKELETON_SKULL);
            add(event, ModItems.SPECTRAL_DUST.get(), 1);
        }
        if (victim instanceof Creeper) head(event, Items.CREEPER_HEAD);
        if (victim instanceof Blaze) {
            add(event, ModItems.ECTOPLASM.get(), 2);
            add(event, Items.BLAZE_ROD, 4);
        }
        if (victim instanceof Ghast) {
            add(event, ModItems.ECTOPLASM.get(), 8);
            add(event, Items.GHAST_TEAR, 6);
        }
        if (victim instanceof Silverfish) add(event, ModItems.SILVER_NUGGET.get(), 2);
        if (victim instanceof Endermite) add(event, ModItems.DIMENSIONAL_SAND.get(), 2);
        if (victim instanceof EnderMan) {
            add(event, ModItems.ECTOPLASM.get(), 2);
            add(event, ModItems.DIMENSIONAL_SAND.get(), 4);
        }
        if (victim instanceof com.bewitchment.entity.ShadowPersonEntity)
            add(event, ModItems.ECTOPLASM.get(), 4);
        if (victim instanceof com.bewitchment.entity.CleaverEntity) {
            add(event, ModItems.HEART.get(), 1);
            add(event, ModItems.HOOF.get(), 2);
            add(event, Items.BEEF, 2);
            add(event, Items.BLAZE_POWDER, 4);
            add(event, ModItems.HELLHOUND_HORN.get(), 2);
        }
        if (victim instanceof com.bewitchment.entity.GhostEntity) {
            add(event, ModItems.ECTOPLASM.get(), 4);
            add(event, ModItems.SPECTRAL_DUST.get(), 1);
        }
        if (victim instanceof com.bewitchment.entity.SnakeEntity)
            add(event, ModItems.ADDERS_FORK.get(), 3);
        if (victim instanceof com.bewitchment.entity.CambionEntity) {
            add(event, ModItems.HELLHOUND_HORN.get(), 2);
            add(event, ModItems.HEART.get(), 1);
            add(event, Items.ROTTEN_FLESH, 2);
            add(event, ModItems.ECTOPLASM.get(), 1);
        }
        if (victim instanceof com.bewitchment.entity.DrudenEntity) {
            add(event, com.bewitchment.registry.ModCypress.SAPLING.get().asItem(), 1);
            add(event, ModItems.HEART.get(), 1);
            add(event, ModItems.OAK_APPLE_GALL.get(), 4);
            add(event, ModItems.HOOF.get(), 2);
            add(event, ModItems.HELLHOUND_HORN.get(), 2);
        }
        if (victim instanceof com.bewitchment.entity.ImpEntity) {
            add(event, ModItems.HEART.get(), 1);
            add(event, ModItems.HOOF.get(), 2);
            add(event, Items.BLAZE_POWDER, 4);
            add(event, ModItems.HELLHOUND_HORN.get(), 2);
        }
        if (victim instanceof com.bewitchment.entity.BlackDogEntity) {
            add(event, ModItems.TONGUE_OF_DOG.get(), 1);
            add(event, ModItems.ECTOPLASM.get(), 4);
            add(event, ModItems.SPECTRAL_DUST.get(), 1);
        }
        if (victim instanceof com.bewitchment.entity.HellhoundEntity) {
            add(event, ModItems.TONGUE_OF_DOG.get(), 1);
            add(event, ModItems.HELLHOUND_HORN.get(), 2);
            add(event, Items.BLAZE_POWDER, 4);
        }
        if (victim instanceof com.bewitchment.entity.FeuerwurmEntity) {
            add(event, ModItems.ADDERS_FORK.get(), 3);
            add(event, Items.BLAZE_POWDER, 2);
            add(event, ModItems.HELLHOUND_HORN.get(), 2);
        }
        if (victim instanceof com.bewitchment.entity.RavenEntity)
            add(event, ModItems.RAVENS_FEATHER.get(), 4);
        if (victim instanceof com.bewitchment.entity.OwlEntity)
            add(event, ModItems.OWLETS_WING.get(), 2);
        if (victim instanceof com.bewitchment.entity.LizardEntity)
            add(event, ModItems.LIZARD_LEG.get(), 4);
        if (victim instanceof com.bewitchment.entity.ToadEntity)
            add(event, ModItems.TOE_OF_FROG.get(), 4);
        if (victim instanceof Vex) {
            add(event, ModItems.ECTOPLASM.get(), 4);
            add(event, ModItems.SPECTRAL_DUST.get(), 1);
        }
        // Legacy elder guardians match both the guardian and elder predicates, so roll both.
        if (victim instanceof Guardian) add(event, ModItems.EYE_OF_OLD.get(), 1);
        if (victim instanceof ElderGuardian) add(event, ModItems.EYE_OF_OLD.get(), 3);
        if (victim instanceof Pig
                || victim instanceof Cow
                || victim instanceof Sheep
                || victim instanceof AbstractHorse) add(event, ModItems.HOOF.get(), 4);
        if (victim instanceof AbstractHorse && victim.getMobType() == MobType.UNDEAD)
            add(event, ModItems.SPECTRAL_DUST.get(), 2);
        if (victim instanceof Wolf) add(event, ModItems.TONGUE_OF_DOG.get(), 1);
        if (victim instanceof Rabbit) add(event, Items.RABBIT_FOOT, 1);
    }

    private static void add(LivingDropsEvent event, Item item, int max) {
        spawn(
                event,
                item,
                AthameRolls.material(
                        event.getEntity().getRandom(), max, event.getLootingLevel()));
    }

    private static void head(LivingDropsEvent event, Item item) {
        spawn(
                event,
                item,
                AthameRolls.head(event.getEntity().getRandom(), event.getLootingLevel()));
    }

    private static void spawn(LivingDropsEvent event, Item item, int count) {
        LivingEntity victim = event.getEntity();
        while (count > 0) {
            var drop = new ItemStack(item);
            int size = Math.min(count, drop.getMaxStackSize());
            if (size <= 0) return;
            drop.setCount(size);
            event.getDrops()
                    .add(
                            new ItemEntity(
                                    victim.level(),
                                    victim.getX(),
                                    victim.getY() + 0.5,
                                    victim.getZ(),
                                    drop));
            count -= size;
        }
    }

    private AthameLoot() {}
}
