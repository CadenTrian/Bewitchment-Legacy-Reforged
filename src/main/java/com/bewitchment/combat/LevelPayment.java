package com.bewitchment.combat;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerXpEvent;

import java.util.function.BooleanSupplier;

/** Fixed level prices. Finish all event callbacks before committing any part of the trade. */
public final class LevelPayment {
    public static boolean charge(Player player, int cost, BooleanSupplier stillValid) {
        if (!(player instanceof ServerPlayer server) || cost <= 0 || player.experienceLevel < cost
                || !stillValid.getAsBoolean()) return false;
        int levels = player.experienceLevel;
        // giveExperienceLevels posts this event and immediately applies even a modified amount.
        // Post it once ourselves so cancellation, discounts and overcharges leave the trade untouched.
        var event = new PlayerXpEvent.LevelChange(player, -cost);
        if (MinecraftForge.EVENT_BUS.post(event) || event.getLevels() != -cost
                || player.experienceLevel != levels || !stillValid.getAsBoolean()) return false;
        server.setExperienceLevels(levels - cost);
        return true;
    }

    private LevelPayment() {}
}
