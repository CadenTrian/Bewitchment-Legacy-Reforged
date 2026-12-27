package com.bewitchment.block;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.Level;
import java.util.function.Supplier;

/** Shared Frostfire/Hellfire collection with vanilla selected-hand and creative behavior. */
public final class BottledFireCollection {
    public static InteractionResult collect(Level world, BlockPos pos, Player player, InteractionHand hand,
                                           BlockHitResult hit, Supplier<Item> filledItem) {
        ItemStack held = player.getItemInHand(hand);
        boolean eligible = !player.isSpectator() && !player.isShiftKeyDown() && player.getAbilities().mayBuild
                && held.getItem() == Items.GLASS_BOTTLE && world.mayInteract(player, pos)
                && player.mayUseItemAt(pos, hit.getDirection(), held);
        return BlockInteractionCommit.apply(eligible, world.isClientSide, () -> world.removeBlock(pos, false), () -> {
            ItemStack filled = new ItemStack(filledItem.get());
            deliver(held, filled, player.isCreative(), stack -> player.setItemInHand(hand, stack),
                    player.getInventory()::add, stack -> player.drop(stack, false));
            world.playSound(null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1, 1.75F);
        });
    }
    public static void deliver(ItemStack held, ItemStack filled, boolean creative,
                               java.util.function.Consumer<ItemStack> replaceHand,
                               java.util.function.Predicate<ItemStack> addInventory,
                               java.util.function.Consumer<ItemStack> drop) {
        if (!creative) held.shrink(1);
        if (held.isEmpty()) replaceHand.accept(filled);
        else if (!addInventory.test(filled)) drop.accept(filled);
    }
    private BottledFireCollection() {}
}