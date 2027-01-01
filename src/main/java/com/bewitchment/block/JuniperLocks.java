package com.bewitchment.block;

import net.minecraft.network.chat.Component;

import com.bewitchment.Bewitchment;
import com.bewitchment.api.event.LockCheckEvent;
import com.bewitchment.item.JuniperKeyItem;
import com.bewitchment.item.SkeletonKeyItem;
import com.bewitchment.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

/** Ordinary key access and a skeleton-key bypass paid after all lock checks. */
@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class JuniperLocks {
    public static boolean lock(BlockState state) { return state.getBlock() instanceof JuniperChestBlock || state.getBlock() instanceof JuniperDoor || state.getBlock() instanceof JuniperGate || state.getBlock() instanceof JuniperTrapdoor; }
    public static BlockPos base(BlockGetter world, BlockPos pos) { return base(world.getBlockState(pos), pos); }
    public static BlockPos base(BlockState state, BlockPos pos) { return state.getBlock() instanceof JuniperDoor && state.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos; }
    public static boolean access(Player player, BlockGetter world, BlockPos pos, boolean message) {
        var target = base(world, pos);
        boolean simulation = !message || player.level().isClientSide;
        boolean ordinary = MinecraftForge.EVENT_BUS.post(new LockCheckEvent(player, target, simulation));
        for (int i = 0; !ordinary && i < player.getInventory().getContainerSize(); i++) {
            var stack = player.getInventory().getItem(i);
            if (!stack.isEmpty()) ordinary = JuniperKeyItem.opens(stack, player.level().dimension().location(), target)
                    || MinecraftForge.EVENT_BUS.post(new LockCheckEvent.KeyCheckEvent(player, target, simulation, stack));
        }
        ItemStack skeleton = ordinary ? ItemStack.EMPTY : SkeletonKeyItem.carried(player);
        int cost = SkeletonKeyItem.cost(world.getBlockState(target).getBlock());
        ItemStack book = skeleton.isEmpty() ? ItemStack.EMPTY : SkeletonKeyItem.powerSource(player, cost);
        boolean bypass = SkeletonKeyItem.canPay(player.experienceLevel, skeleton, book, cost);
        java.util.function.BooleanSupplier payment = bypass && !simulation
                ? SkeletonKeyItem.payment(player, skeleton, book, cost) : () -> false;
        var checked = new LockCheckEvent.LockCheckedEvent(player, target, simulation, ordinary || bypass, message);
        boolean canceled = MinecraftForge.EVENT_BUS.post(checked);
        boolean opened = resolve(checked, canceled, bypass, payment);
        if (!opened && checked.shouldSendMessage() && !simulation) {
            String reason = "message.bewitchment.juniper_locked";
            if (!skeleton.isEmpty() && !canceled && !bypass) reason = player.experienceLevel < SkeletonKeyItem.LEVEL_COST
                    ? "message.bewitchment.skeleton_key_xp" : "message.bewitchment.skeleton_key_power";
            player.displayClientMessage(Component.translatable(reason, cost), true);
        }
        return opened;
    }
    public static boolean resolve(LockCheckEvent.LockCheckedEvent event, boolean canceled, boolean bypass, java.util.function.BooleanSupplier payment) {
        return !canceled && event.isOpened() && (!bypass || event.isSimulation() || payment.getAsBoolean());
    }
    public static void placed(Level level, BlockPos pos, LivingEntity entity) {
        if (level.isClientSide || !(entity instanceof Player player)) return;
        var key = new ItemStack(ModItems.JUNIPER_KEY.get());
        key.setTag(JuniperKeyItem.binding(level.dimension().location(), base(level, pos)));
        if (!player.getInventory().add(key)) player.drop(key, false);
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void broken(BlockEvent.BreakEvent event) {
        if (!event.getPlayer().isCreative() && lock(event.getState()) && !access(event.getPlayer(), event.getLevel(), event.getPos(), true)) event.setCanceled(true);
    }
    private JuniperLocks() {}
}
