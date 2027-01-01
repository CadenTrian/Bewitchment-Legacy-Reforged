package com.bewitchment.machine;

import com.bewitchment.entity.LeonardEntity;
import com.bewitchment.registry.ModClothing;
import com.bewitchment.world.DemonPledges;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.AABB;

/** Alchemist and Leonard bonuses are captured once, when bottling begins. */
public final class BrewBonuses {
    public final boolean alchemist;
    public final int leonards;

    private BrewBonuses(boolean alchemist, int leonards) {
        this.alchemist = alchemist;
        this.leonards = leonards;
    }

    public static BrewBonuses forPlayer(ServerPlayer player) {
        boolean alchemist = ModClothing.hasSet(player, "alchemist");
        int count = 0;
        if (DemonPledges.get(player.serverLevel())
                .has(player.getUUID(), DemonPledges.Patron.LEONARD)) {
            AABB area =
                    new AABB(
                            player.getX() - 32,
                            player.getY() - 32,
                            player.getZ() - 32,
                            player.getX() + 32,
                            player.getY() + 32,
                            player.getZ() + 32);
            count =
                    player.serverLevel()
                            .getEntitiesOfClass(
                                    LeonardEntity.class, area, entity -> entity.isAlive())
                            .size();
        }
        return new BrewBonuses(alchemist, count);
    }
}
