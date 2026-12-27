package com.bewitchment.item;

import com.google.common.collect.MapMaker;
import net.minecraft.block.Block;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.concurrent.TickDelayedTask;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

/** Forge restores the original stack while listeners decide whether to allow placement. */
@Mod.EventBusSubscriber(modid = "bewitchment")
public abstract class BottledFireItem extends BlockItem {
    // Snapshot identity keeps a cancelled attempt separate from a retry on the same block.
    private static final Map<BlockSnapshot, Hand> HANDS = new MapMaker().weakKeys().makeMap();

    protected BottledFireItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public ActionResultType place(BlockItemUseContext context) {
        World world = context.getLevel();
        int first = world.capturedBlockSnapshots.size();
        ActionResultType result = super.place(context);
        PlayerEntity player = context.getPlayer();
        if (result.consumesAction() && !world.isClientSide && player != null && !player.abilities.instabuild) {
            if (world.captureBlockSnapshots && world.capturedBlockSnapshots.size() > first) {
                HANDS.put(world.capturedBlockSnapshots.get(first), context.getHand());
            } else {
                giveGlass(player, context.getHand());
            }
        }
        return result;
    }

    @SubscribeEvent(receiveCanceled = true)
    public static void placed(BlockEvent.EntityPlaceEvent event) {
        Hand hand = HANDS.remove(event.getBlockSnapshot());
        if (hand == null || !(event.getEntity() instanceof PlayerEntity)) return;
        PlayerEntity player = (PlayerEntity) event.getEntity();
        MinecraftServer server = player.getServer();
        if (server == null) return;
        // Queue even on the server thread so LOWEST listeners can still cancel.
        server.tell(new TickDelayedTask(server.getTickCount(), () -> {
            if (!event.isCanceled() && !player.removed) giveGlass(player, hand);
        }));
    }

    private static void giveGlass(PlayerEntity player, Hand hand) {
        ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
        if (player.getItemInHand(hand).isEmpty()) player.setItemInHand(hand, bottle);
        else if (!player.inventory.add(bottle)) player.drop(bottle, false);
    }
}
