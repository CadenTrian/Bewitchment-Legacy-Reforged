package com.bewitchment.item;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.entity.*;
import com.bewitchment.registry.ModBrooms;
import com.bewitchment.registry.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;

import java.util.*;

public final class BroomItem extends Item {
    public static final TagKey<Block> SWEEPABLE =
            BlockTags.create(ResourceLocation.parse("bewitchment:broom_sweepables"));
    private static final Set<UUID> ACTIVE = new HashSet<>(); // Server main thread only.
    public final BroomRules.Kind kind;

    public BroomItem(BroomRules.Kind kind) {
        super(new Properties().stacksTo(1).tab(ModItems.TAB));
        this.kind = kind;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        BlockPos pos = context.getClickedPos();
        if (player == null
                || player.isSpectator()
                || !player.getAbilities().mayBuild
                || !LoadedChunks.at(context.getLevel(), pos)
                || !context.getLevel().mayInteract(player, pos)
                || !player.mayUseItemAt(pos, context.getClickedFace(), context.getItemInHand()))
            return InteractionResult.FAIL;
        if (context.getLevel().isClientSide) return InteractionResult.SUCCESS;
        if (!ACTIVE.add(player.getUUID())) return InteractionResult.FAIL;
        try {
            ServerLevel world = (ServerLevel) context.getLevel();
            if (kind == null) {
                if (!world.getBlockState(pos).is(SWEEPABLE)) return InteractionResult.PASS;
                if (!(player instanceof ServerPlayer)
                        || net.minecraftforge.common.ForgeHooks.onBlockBreakEvent(
                                        world,
                                        ((ServerPlayer) player).gameMode.getGameModeForPlayer(),
                                        (ServerPlayer) player,
                                        pos)
                                < 0) return InteractionResult.FAIL;
                if (!world.getBlockState(pos).is(SWEEPABLE)
                        || !world.destroyBlock(pos, true, player)) return InteractionResult.FAIL;
                world.playSound(
                        null,
                        pos,
                        ModBrooms.SWEEP.get(),
                        SoundSource.BLOCKS,
                        .8F,
                        .8F + world.random.nextFloat() * .4F);
                world.sendParticles(
                        net.minecraft.core.particles.ParticleTypes.SWEEP_ATTACK,
                        pos.getX() + .5,
                        pos.getY() + .1,
                        pos.getZ() + .5,
                        1,
                        0,
                        0,
                        0,
                        0);
                return InteractionResult.CONSUME;
            }
            BroomEntity broom = ModBrooms.ENTITIES.get(kind).get().create(world);
            if (broom == null) return InteractionResult.FAIL;
            broom.moveTo(pos.getX() + .5, pos.getY() + 1, pos.getZ() + .5, player.getYRot(), 0);
            broom.setItem(context.getItemInHand());
            if (!BroomEntity.loadedSpace(world, broom.getBoundingBox())
                    || !world.noCollision(broom)
                    || world.containsAnyLiquid(broom.getBoundingBox())
                    || !world.addFreshEntity(broom)) return InteractionResult.FAIL;
            context.getItemInHand().shrink(1);
            return InteractionResult.CONSUME;
        } finally {
            ACTIVE.remove(player.getUUID());
        }
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return stack.hasTag();
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            net.minecraft.world.level.Level world,
            List<net.minecraft.network.chat.Component> lines,
            net.minecraft.world.item.TooltipFlag flag) {
        com.bewitchment.machine.SigilKind sigil =
                stack.hasTag() ? BroomRules.sigil(stack.getTag().getString("sigil")) : null;
        if (sigil != null)
            lines.add(
                    net.minecraft.network.chat.Component.translatable(
                            "item." + sigil.id().replace(':', '.')));
    }
}
