package com.bewitchment.combat;

import com.bewitchment.machine.VillagerFortunePlacement;
import com.bewitchment.registry.ModCreatures;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;

/** Legacy eleven-member pet pool; modern cats replace the old tameable ocelot. */
public final class PetFortunes {
    public static final int POOL_SIZE = 11;

    public static EntityType<? extends Mob> type(int roll) {
        switch (Math.floorMod(roll, POOL_SIZE)) {
            case 0:
                return EntityType.CAT;
            case 1:
                return EntityType.WOLF;
            case 2:
                return EntityType.HORSE;
            case 3:
                return EntityType.DONKEY;
            case 4:
                return EntityType.MULE;
            case 5:
                return EntityType.LLAMA;
            case 6:
                return EntityType.PARROT;
            case 7:
                return ModCreatures.OWL.get();
            case 8:
                return ModCreatures.RAVEN.get();
            case 9:
                return ModCreatures.SNAKE.get();
            default:
                return ModCreatures.TOAD.get();
        }
    }

    public static boolean spawn(Player player) {
        if (!(player.level() instanceof ServerLevel) || !PlayerFortunes.eligible(player))
            return false;
        ServerLevel world = (ServerLevel) player.level();
        Mob pet = type(player.getRandom().nextInt(POOL_SIZE)).create(world);
        if (pet == null) return false;
        BlockPos origin = player.blockPosition();
        BlockPos pos =
                VillagerFortunePlacement.find(
                        () ->
                                VillagerFortunePlacement.candidate(
                                        origin,
                                        world.random.nextGaussian(),
                                        world.random.nextGaussian()),
                        candidate -> FortuneEncounterSpace.fits(world, pet, candidate));
        if (pos == null) return false;
        pet.moveTo(pos.getX() + .5, pos.getY(), pos.getZ() + .5, world.random.nextInt(360), 0);
        pet.finalizeSpawn(world, world.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
        // Set ownership before insertion without awarding tame advancements for rejected entities.
        if (pet instanceof TamableAnimal) {
            ((TamableAnimal) pet).setOwnerUUID(player.getUUID());
            ((TamableAnimal) pet).setTame(true);
        } else if (pet instanceof AbstractHorse) {
            ((AbstractHorse) pet).setOwnerUUID(player.getUUID());
            ((AbstractHorse) pet).setTamed(true);
        }
        if (!FortuneEncounterSpace.fits(world, pet, pos) || !world.addFreshEntity(pet))
            return false;
        if (player instanceof net.minecraft.server.level.ServerPlayer
                && (pet instanceof TamableAnimal || pet instanceof AbstractHorse))
            net.minecraft.advancements.CriteriaTriggers.TAME_ANIMAL.trigger(
                    (net.minecraft.server.level.ServerPlayer) player,
                    (net.minecraft.world.entity.animal.Animal) pet);
        return true;
    }

    private PetFortunes() {}
}
