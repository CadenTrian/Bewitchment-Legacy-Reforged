package com.bewitchment.combat;

import net.minecraftforge.registries.ForgeRegistries;
import com.bewitchment.Bewitchment;
import com.bewitchment.entity.BafometyrEntity;
import com.bewitchment.entity.CambionEntity;
import com.bewitchment.entity.FeuerwurmEntity;
import com.bewitchment.entity.Pledgeable;
import com.bewitchment.entity.SummonableMonster;
import com.bewitchment.world.DemonPledges;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class PledgeEffects {
    public static DemonPledges.Patron protector(Class<?> type) {
        if (BafometyrEntity.class.isAssignableFrom(type)
                || FeuerwurmEntity.class.isAssignableFrom(type))
            return DemonPledges.Patron.BAPHOMET;
        if (CambionEntity.class.isAssignableFrom(type)) return DemonPledges.Patron.LEONARD;
        return null;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void target(LivingChangeTargetEvent event) {
        if (!(event.getEntity().level() instanceof ServerLevel level)
                || !(event.getEntity() instanceof Mob mob)) return;
        // Forge redirects happen after the mob's initial setTarget check.
        if (mob instanceof SummonableMonster guard && guard.isSummoner(event.getNewTarget())) {
            event.setNewTarget(null);
            return;
        }
        if (!(event.getNewTarget() instanceof Player player)) return;
        var patron = mob instanceof Pledgeable demon ? demon.patron() : protector(mob.getClass());
        if (patron != null && DemonPledges.get(level).has(player.getUUID(), patron))
            event.setNewTarget(null);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void hurt(LivingHurtEvent event) {
        if (event.isCanceled()
                || !(event.getEntity().level() instanceof ServerLevel level)
                || !(event.getEntity() instanceof Pledgeable demon)
                || !(event.getSource().getEntity() instanceof Player player)) return;
        if (DemonPledges.get(level).remove(player.getUUID(), demon.patron()))
            demon.pledgeChanged(player, false);
    }

    public static boolean token(
            DemonPledges.Patron patron, net.minecraft.resources.ResourceLocation item) {
        return patron != null
                && net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                "bewitchment",
                                patron == DemonPledges.Patron.BAPHOMET
                                        ? "pentacle"
                                        : "green_candle")
                        .equals(item);
    }

    public static boolean clothing(String head, String chest, String legs) {
        for (String family : new String[] {"witches", "alchemist", "besmirched", "green_witch"}) {
            String prefix = "bewitchment:" + family + "_";
            if ((head.equals(prefix + "hat")
                            || head.equals(prefix + (family.equals("witches") ? "cowl" : "hood")))
                    && chest.equals(prefix + "robes")
                    && legs.equals(prefix + "pants")) return true;
        }
        return false;
    }

    public static boolean dressed(Player player) {
        return com.bewitchment.registry.ModClothing.hasSet(player, "witches")
                || com.bewitchment.registry.ModClothing.hasSet(player, "alchemist")
                || com.bewitchment.registry.ModClothing.hasSet(player, "besmirched")
                || com.bewitchment.registry.ModClothing.hasSet(player, "green_witch");
    }

    public static boolean eat(Player player) {
        if (!(player.level() instanceof ServerLevel level)
                || !player.isAlive()
                || player.isSpectator()
                || !dressed(player)) return false;
        var area =
                new net.minecraft.world.phys.AABB(
                        player.getX() - 8,
                        player.getY() - 5,
                        player.getZ() - 8,
                        player.getX() + 8,
                        player.getY() + 5,
                        player.getZ() + 8);
        var demon =
                level
                        .getEntitiesOfClass(
                                Mob.class, area, mob -> mob.isAlive() && mob instanceof Pledgeable)
                        .stream()
                        .min(
                                java.util.Comparator.comparingDouble(
                                                (Mob mob) -> mob.distanceToSqr(player))
                                        .thenComparing(mob -> mob.getUUID().toString()))
                        .orElse(null);
        if (demon == null) return false;
        var pledgeable = (Pledgeable) demon;
        if (!token(pledgeable.patron(), ForgeRegistries.ITEMS.getKey(player.getOffhandItem().getItem())))
            return false;
        boolean changed = DemonPledges.get(level).add(player.getUUID(), pledgeable.patron());
        pledgeable.pledgeChanged(player, true);
        if (demon.getTarget() == player) demon.setTarget(null);
        level.playSound(
                null,
                player.blockPosition(),
                net.minecraft.sounds.SoundEvents.EVOKER_CAST_SPELL,
                net.minecraft.sounds.SoundSource.PLAYERS,
                2.5F,
                1);
        return changed;
    }

    private PledgeEffects() {}
}
