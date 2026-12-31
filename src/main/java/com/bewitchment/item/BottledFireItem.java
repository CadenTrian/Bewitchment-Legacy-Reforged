package com.bewitchment.item;

import com.google.common.collect.MapMaker;

import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

/** Return glass only once Forge has committed the corresponding fire placement. */
@Mod.EventBusSubscriber(modid = "bewitchment")
public abstract class BottledFireItem extends BlockItem {
    // Weak identity keys distinguish repeated attempts at the same position, even in one tick.
    private static final Map<BlockSnapshot, InteractionHand> HANDS =
            new MapMaker().weakKeys().makeMap();

    protected BottledFireItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult place(BlockPlaceContext context) {
        var level = context.getLevel();
        var player = context.getPlayer();
        int first = level.capturedBlockSnapshots.size();
        InteractionResult result = super.place(context);
        if (result.consumesAction()
                && !level.isClientSide
                && player != null
                && !player.isCreative()) {
            if (level.captureBlockSnapshots && level.capturedBlockSnapshots.size() > first) {
                // ForgeHooks restores the pre-placement stack before posting EntityPlaceEvent.
                // Replacing that stack here would prevent rollback of the last filled bottle.
                HANDS.put(level.capturedBlockSnapshots.get(first), context.getHand());
            } else {
                giveGlass(player, context.getHand());
            }
        }
        return result;
    }

    @SubscribeEvent
    public static void placed(BlockEvent.EntityPlaceEvent event) {
        var hand = HANDS.remove(event.getBlockSnapshot());
        if (hand == null
                || !(event.getEntity() instanceof Player player)
                || !(event.getLevel() instanceof ServerLevel level)) return;
        // Even a later listener at the lowest priority may still cancel. Inspect the
        // final event result on the server queue after the placement call returns.
        var server = level.getServer();
        server.tell(
                new TickTask(
                        server.getTickCount(),
                        () -> {
                            if (!event.isCanceled() && !player.isRemoved()) giveGlass(player, hand);
                        }));
    }

    private static void giveGlass(Player player, InteractionHand hand) {
        ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
        if (player.getItemInHand(hand).isEmpty()) player.setItemInHand(hand, bottle);
        else if (!player.getInventory().add(bottle)) player.drop(bottle, false);
    }
}
