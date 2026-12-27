package com.bewitchment.item;

import com.bewitchment.registry.ModItems;

import net.minecraft.network.chat.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.*;
import net.minecraft.tags.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.*;

public final class TaglockItem extends Item {
    private static final TagKey<EntityType<?>> EXCLUDED =
            TagKey.create(
                    net.minecraft.core.Registry.ENTITY_TYPE_REGISTRY,
                    ResourceLocation.fromNamespaceAndPath("bewitchment", "taglock_immune"));

    public TaglockItem() {
        super(new Properties().tab(ModItems.TAB));
    }

    public static boolean eligible(LivingEntity entity) {
        return entity.isAlive() && !entity.getType().is(EXCLUDED);
    }

    public static boolean bound(ItemStack stack) {
        return stack.hasTag() && !stack.getTag().getString("boundId").isEmpty();
    }

    public static boolean empty(ItemStack stack) {
        return stack.getItem() == ModItems.TAGLOCK.get() && !bound(stack);
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        Player player = context.getPlayer();
        Level world = context.getLevel();
        net.minecraft.world.level.block.state.BlockState state =
                world.getBlockState(context.getClickedPos());
        if (player == null
                || !player.isShiftKeyDown()
                || !empty(context.getItemInHand())
                || !(state.getBlock() instanceof net.minecraft.world.level.block.BedBlock))
            return InteractionResult.PASS;
        if (world.isClientSide) return InteractionResult.SUCCESS;
        net.minecraft.core.BlockPos head =
                state.getValue(net.minecraft.world.level.block.BedBlock.PART)
                                == net.minecraft.world.level.block.state.properties.BedPart.HEAD
                        ? context.getClickedPos()
                        : context.getClickedPos()
                                .relative(
                                        state.getValue(
                                                net.minecraft.world.level.block.BedBlock.FACING));
        net.minecraft.core.BlockPos foot =
                head.relative(
                        state.getValue(net.minecraft.world.level.block.BedBlock.FACING)
                                .getOpposite());
        for (net.minecraft.server.level.ServerPlayer target :
                world.getServer().getPlayerList().getPlayers()) {
            if (target.getRespawnDimension().equals(world.dimension())
                    && (head.equals(target.getRespawnPosition())
                            || foot.equals(target.getRespawnPosition()))) {
                if (!giveBound(
                        player, context.getHand(), target.getUUID(), target.getName().getString()))
                    return InteractionResult.FAIL;
                world.playSound(
                        null,
                        context.getClickedPos(),
                        SoundEvents.EXPERIENCE_ORB_PICKUP,
                        SoundSource.PLAYERS,
                        1,
                        1);
                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.PASS;
    }

    public static boolean giveBound(Player player, InteractionHand hand, UUID id, String name) {
        ItemStack held = player.getItemInHand(hand);
        if (player.level.isClientSide
                || !empty(held)
                || id == null
                || name == null
                || name.isEmpty()) return false;
        boolean creative = player.getAbilities().instabuild;
        // Player.interactOn clears the hand if the original stack became empty, even
        // if an item installed a replacement. Bind the last blank in place.
        boolean single = !creative && held.getCount() == 1;
        ItemStack result = single ? held : held.copy();
        result.setCount(1);
        result.getOrCreateTag().putString("boundId", id.toString());
        result.getOrCreateTag().putString("boundName", name);
        var inventory = player.getInventory();
        if (!single) {
            boolean fits =
                    inventory.getFreeSlot() >= 0
                            || inventory.getSlotWithRemainingSpace(result) >= 0;
            if (!fits || !inventory.add(result)) {
                // Toss and entity-join listeners run before the blank is consumed.
                // A replacement in the hand must not produce a free bound taglock.
                var before = held.copy();
                var dropped = player.drop(result, false);
                if (dropped == null || !dropped.isAddedToWorld() || dropped.isRemoved())
                    return false;
                if (player.getItemInHand(hand) != held || !ItemStack.matches(held, before)) {
                    dropped.discard();
                    return false;
                }
            }
            if (!creative) held.shrink(1);
        }
        inventory.setChanged();
        return true;
    }

    @Override
    public InteractionResult interactLivingEntity(
            ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!empty(stack) || !eligible(target)) return InteractionResult.PASS;
        if (!player.level.isClientSide
                && !giveBound(player, hand, target.getUUID(), target.getName().getString()))
            return InteractionResult.FAIL;
        return InteractionResult.sidedSuccess(player.level.isClientSide);
    }

    @Override
    public void appendHoverText(
            ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flag) {
        if (bound(stack))
            tooltip.add(
                    new TranslatableComponent(
                            "tooltip.bewitchment.taglock", stack.getTag().getString("boundName")));
    }
}
