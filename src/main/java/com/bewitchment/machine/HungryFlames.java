package com.bewitchment.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.phys.AABB;

/** Legacy two-second, one-item-per-stack smelting pulse. */
public final class HungryFlames {
    public static boolean due(long gameTime) {
        return Math.floorMod(gameTime, 40L) == 0;
    }

    public static AABB bounds(BlockPos center) {
        return new AABB(center).inflate(3);
    }

    static final class Outcome {
        final ItemStack remaining, product;
        final int experience;

        Outcome(ItemStack remaining, ItemStack product, int experience) {
            this.remaining = remaining;
            this.product = product;
            this.experience = experience;
        }
    }

    static Outcome plan(ItemStack input, ItemStack cooked, double roll) {
        if (input.isEmpty()
                || input.getItem().hasCraftingRemainingItem(input)
                || cooked.isEmpty()
                || cooked.getCount() > cooked.getMaxStackSize()) return null;
        if (!Double.isFinite(roll) || roll < 0 || roll >= 1)
            throw new IllegalArgumentException("Invalid smelting roll");
        ItemStack remaining = input.copy();
        remaining.shrink(1);
        return new Outcome(
                remaining, roll < .7 ? cooked.copy() : ItemStack.EMPTY, roll < .7 ? 0 : 2);
    }

    public static void tick(ServerLevel world, BlockPos center) {
        world.sendParticles(
                ParticleTypes.FLAME,
                center.getX() + .5,
                center.getY() + .25,
                center.getZ() + .5,
                1,
                2,
                .25,
                2,
                .05);
        if (!due(world.getGameTime())) return;
        // This snapshot excludes outputs spawned during the current pulse.
        for (ItemEntity entity : world.getEntitiesOfClass(ItemEntity.class, bounds(center))) {
            if (!entity.isAlive()) continue;
            ItemStack input = entity.getItem().copy();
            if (input.isEmpty() || input.getItem().hasCraftingRemainingItem(input)) continue;
            ItemStack unit = input.copy();
            unit.setCount(1);
            SimpleContainer inventory = new SimpleContainer(unit);
            ItemStack cooked =
                    world.getRecipeManager()
                            .getRecipeFor(RecipeType.SMELTING, inventory, world)
                            .map(recipe -> recipe.assemble(inventory, world.registryAccess()))
                            .orElse(ItemStack.EMPTY);
            if (cooked.isEmpty()) continue;
            Outcome result = plan(input, cooked, world.random.nextDouble());
            if (result == null) continue;
            Entity output;
            if (result.product.isEmpty())
                output =
                        new ExperienceOrb(
                                world,
                                entity.getX(),
                                entity.getY(),
                                entity.getZ(),
                                result.experience);
            else {
                ItemEntity item =
                        new ItemEntity(
                                world, entity.getX(), entity.getY(), entity.getZ(), result.product);
                item.setDefaultPickUpDelay();
                output = item;
            }
            // Reserve the input before spawning. Failed spawn restores it only if a callback has
            // not altered it.
            entity.setItem(result.remaining.copy());
            if (!world.addFreshEntity(output)) {
                if (entity.isAlive() && ItemStack.matches(entity.getItem(), result.remaining))
                    entity.setItem(input);
            } else if (entity.getItem().isEmpty()) entity.discard();
        }
    }

    private HungryFlames() {}
}
