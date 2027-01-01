package com.bewitchment.machine;

import com.bewitchment.item.GrimoireMagiaItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;

/** Legacy ritual costs: nearest altar first, then one carried grimoire. */
public final class RitualPower {
    public static int startingCost(int cost, boolean visage) {
        if (cost < 0) throw new IllegalArgumentException("Negative ritual power");
        return visage ? (int)(cost * .85) : cost;
    }
    public static boolean pay(ServerLevel level, BlockPos origin, Player player, int amount) {
        if (amount < 0 || player.level() != level || !player.isAlive() || player.isSpectator()) return false;
        if (amount == 0) return true;
        AltarTile altar = AltarTile.nearest(level, origin);
        return altar != null && altar.tryDrainMagic(amount) || GrimoireMagiaItem.drain(player, amount);
    }
    private RitualPower() {}
}
