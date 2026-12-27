package com.bewitchment.block;

import com.bewitchment.combat.PlayerFortunes;
import com.bewitchment.item.GrimoireMagiaItem;
import com.bewitchment.machine.*;
import com.bewitchment.registry.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Stateless fortune reader; pending fortunes persist on the player. */
public final class CrystalBallBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(3, 0, 3, 13, 12, 13);

    public CrystalBallBlock() {
        super(Properties.of(Material.GLASS).strength(1, 2).sound(SoundType.GLASS).noOcclusion());
    }

    @Override
    public VoxelShape getShape(
            BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (world.isClientSide) return InteractionResult.SUCCESS;
        if (player.getMainHandItem().getItem() == ModItems.TAGLOCK.get()) {
            com.bewitchment.combat.PlayerTarot.read(
                    player,
                    world.mayInteract(player, pos),
                    amount -> pay(world, pos, player, amount));
            return InteractionResult.CONSUME;
        }
        CrystalBallReading.Result result =
                CrystalBallReading.read(
                        player.getUUID(),
                        new CrystalBallReading.Access() {
                            public boolean eligible() {
                                return PlayerFortunes.eligible(player)
                                        && world.mayInteract(player, pos);
                            }

                            public boolean taglock() {
                                return player.getMainHandItem().getItem() == ModItems.TAGLOCK.get();
                            }

                            public boolean pending() {
                                return PlayerFortunes.read(player).kind() != null;
                            }

                            public boolean pay(int amount) {
                                return CrystalBallBlock.pay(world, pos, player, amount);
                            }

                            public void assign() {
                                PlayerFortunes.assign(
                                        player,
                                        CrystalBallReading.choose(
                                                player.getRandom()
                                                        .nextInt(
                                                                FortuneData.Kind.values().length)));
                            }
                        });
        FortuneData.Kind fortune = PlayerFortunes.read(player).kind();
        player.displayClientMessage(
                new TranslatableComponent(
                        "crystal_ball.bewitchment."
                                + result.name().toLowerCase(java.util.Locale.ROOT),
                        fortune == null
                                ? ""
                                : new TranslatableComponent("fortune.bewitchment." + fortune.id)),
                true);
        return InteractionResult.CONSUME;
    }

    private static boolean pay(Level world, BlockPos pos, Player player, int amount) {
        AltarTile altar = AltarTile.nearest((ServerLevel) world, pos);
        return (altar != null && altar.tryDrainMagic(amount))
                || GrimoireMagiaItem.drain(player, amount);
    }
}
