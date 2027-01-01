package com.bewitchment.combat;

import com.bewitchment.machine.VillagerFortunePlacement;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.entity.player.Player;

/** One ordinary villager encounter, without chunk loading or persistent retry work. */
public final class VillagerFortunes {
    private static final VillagerProfession[] PROFESSIONS = {
        VillagerProfession.ARMORER, VillagerProfession.BUTCHER, VillagerProfession.CARTOGRAPHER,
        VillagerProfession.CLERIC, VillagerProfession.FARMER, VillagerProfession.FISHERMAN,
        VillagerProfession.FLETCHER, VillagerProfession.LEATHERWORKER, VillagerProfession.LIBRARIAN,
        VillagerProfession.MASON, VillagerProfession.SHEPHERD, VillagerProfession.TOOLSMITH,
        VillagerProfession.WEAPONSMITH
    };

    public static VillagerProfession profession(int roll) {
        return PROFESSIONS[Math.floorMod(roll, PROFESSIONS.length)];
    }

    public static boolean spawn(Player player, boolean child) {
        if (!(player.level() instanceof ServerLevel) || !PlayerFortunes.eligible(player))
            return false;
        ServerLevel world = (ServerLevel) player.level();
        BlockPos origin = player.blockPosition();
        Villager villager = EntityType.VILLAGER.create(world);
        if (villager == null) return false;
        BlockPos landing =
                VillagerFortunePlacement.find(
                        () ->
                                VillagerFortunePlacement.candidate(
                                        origin,
                                        player.getRandom().nextGaussian(),
                                        player.getRandom().nextGaussian()),
                        pos -> FortuneEncounterSpace.fits(world, villager, pos));
        if (landing == null) return false;
        villager.moveTo(
                landing.getX() + .5,
                landing.getY(),
                landing.getZ() + .5,
                player.getRandom().nextInt(360),
                0);
        villager.finalizeSpawn(
                world, world.getCurrentDifficultyAt(landing), MobSpawnType.EVENT, null, null);
        villager.setAge(child ? VillagerFortunePlacement.CHILD_AGE : 0);
        villager.setVillagerData(
                villager.getVillagerData()
                        .setType(VillagerType.byBiome(world.getBiome(landing)))
                        .setProfession(profession(player.getRandom().nextInt(PROFESSIONS.length))));
        // Recheck after initialization; do not repeatedly invoke insertion callbacks.
        return FortuneEncounterSpace.fits(world, villager, landing)
                && world.addFreshEntity(villager);
    }

    private VillagerFortunes() {}
}
