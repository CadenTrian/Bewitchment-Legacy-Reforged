package com.bewitchment.block;

import com.bewitchment.item.TaglockItem;
import com.bewitchment.machine.SiphoningFlowerTile;
import com.bewitchment.registry.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public final class SiphoningFlowerBlock extends BushBlock implements EntityBlock {
    public SiphoningFlowerBlock() {
        super(Properties.copy(Blocks.POPPY));
    }

    @net.minecraftforge.api.distmarker.OnlyIn(net.minecraftforge.api.distmarker.Dist.CLIENT)
    @Override
    public void animateTick(
            BlockState state,
            net.minecraft.world.level.Level world,
            BlockPos pos,
            net.minecraft.util.RandomSource random) {
        Player player = net.minecraft.client.Minecraft.getInstance().player;
        BlockEntity found = world.getBlockEntity(pos);
        if (player != null && found instanceof SiphoningFlowerTile) {
            SiphoningFlowerTile tile = (SiphoningFlowerTile) found;
            if (tile.boundId != null && player.getUUID().equals(tile.owner))
                world.addParticle(
                        net.minecraft.core.particles.DustParticleOptions.REDSTONE,
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        0,
                        0,
                        0);
        }
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SiphoningFlowerTile(pos, state);
    }

    @Override
    public void setPlacedBy(
            net.minecraft.world.level.Level world,
            BlockPos pos,
            BlockState state,
            LivingEntity placer,
            ItemStack stack) {
        if (!world.isClientSide
                && placer != null
                && world.getBlockEntity(pos) instanceof SiphoningFlowerTile) {
            SiphoningFlowerTile tile = (SiphoningFlowerTile) world.getBlockEntity(pos);
            tile.owner = placer.getUUID();
            tile.changed();
        }
    }

    @Override
    public void entityInside(
            BlockState state, net.minecraft.world.level.Level world, BlockPos pos, Entity entity) {
        if (world.isClientSide
                || !(entity instanceof LivingEntity)
                || !TaglockItem.eligible((LivingEntity) entity)) return;
        BlockEntity found = world.getBlockEntity(pos);
        if (found instanceof SiphoningFlowerTile) {
            SiphoningFlowerTile tile = (SiphoningFlowerTile) found;
            if (tile.boundId == null) {
                tile.boundId = entity.getUUID();
                tile.boundName = entity.getName().getString();
                tile.changed();
                entity.hurt(net.minecraft.world.damagesource.DamageSource.CACTUS, 2);
            }
        }
    }

    @Override
    public InteractionResult use(
            BlockState state,
            net.minecraft.world.level.Level world,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND
                || !(world.getBlockEntity(pos) instanceof SiphoningFlowerTile))
            return InteractionResult.PASS;
        SiphoningFlowerTile tile = (SiphoningFlowerTile) world.getBlockEntity(pos);
        if (tile.boundId == null) return InteractionResult.PASS;
        if (player.isShiftKeyDown()
                && player.getMainHandItem().isEmpty()
                && player.getUUID().equals(tile.owner)) {
            if (!world.isClientSide) tile.clear();
            return InteractionResult.sidedSuccess(world.isClientSide);
        }
        if (!player.isShiftKeyDown()
                && player.getMainHandItem().getItem() == ModItems.BOLINE.get()
                && TaglockItem.empty(player.getOffhandItem())) {
            if (!world.isClientSide) {
                if (!TaglockItem.giveBound(
                        player, InteractionHand.OFF_HAND, tile.boundId, tile.boundName))
                    return InteractionResult.FAIL;
                tile.clear();
                player.getMainHandItem()
                        .hurtAndBreak(
                                1,
                                player,
                                wearer -> wearer.broadcastBreakEvent(InteractionHand.MAIN_HAND));
            }
            return InteractionResult.sidedSuccess(world.isClientSide);
        }
        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            net.minecraft.world.level.BlockGetter world,
            List<Component> tooltip,
            TooltipFlag flag) {
        tooltip.add(
                Component.translatable("tooltip.bewitchment.siphoning_flower")
                        .withStyle(net.minecraft.ChatFormatting.RED));
    }
}
