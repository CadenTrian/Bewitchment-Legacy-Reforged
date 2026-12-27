package com.bewitchment.item;

import com.bewitchment.api.event.VoodooEvent;
import com.bewitchment.registry.ModItems;

import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;

import java.util.UUID;

public final class VoodooPoppetItem extends PoppetItem {
    private static final String LAVA_ATTEMPT = "bewitchment:voodoo_lava_attempted";

    public VoodooPoppetItem() {
        super(Kind.VOODOO);
    }

    private static LivingEntity target(ServerLevel world, ItemStack stack) {
        UUID id = binding(stack);
        Entity entity = id == null ? null : world.getEntity(id);
        return entity instanceof LivingEntity && entity.isAlive() ? (LivingEntity) entity : null;
    }

    public static boolean playerAttackAllowed(
            boolean self, boolean knownCaster, boolean pvp, boolean friendlyFireAllowed) {
        return self || knownCaster && pvp && friendlyFireAllowed;
    }

    private static boolean allowed(ServerLevel world, Player caster, LivingEntity target) {
        if (target.isSpectator()) return false;
        if (!(target instanceof Player)) return true;
        return playerAttackAllowed(
                caster == target,
                caster != null,
                world.getServer().isPvpAllowed(),
                caster != null && ((Player) target).canHarmPlayer(caster));
    }

    private static void message(Player player, String key) {
        player.displayClientMessage(new TranslatableComponent("poppet." + key), true);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (binding(stack) == null || !player.isShiftKeyDown())
            return super.use(world, player, hand);
        if (world.isClientSide) return InteractionResultHolder.success(stack);
        if (stack.getDamageValue() >= Kind.VOODOO.uses) return InteractionResultHolder.fail(stack);
        var inventory = player.getInventory();
        int slot = 0;
        while (slot < inventory.getContainerSize()
                && !inventory.getItem(slot).is(ModItems.BONE_NEEDLE.get())) slot++;
        if (slot == inventory.getContainerSize()) {
            message(player, "need_needle");
            return InteractionResultHolder.fail(stack);
        }
        ItemStack needle = inventory.getItem(slot);
        LivingEntity target = target((ServerLevel) world, stack);
        if (target == null) {
            message(player, "not_found");
            return InteractionResultHolder.fail(stack);
        }
        if (!allowed((ServerLevel) world, player, target)) {
            message(player, "pvp_blocked");
            return InteractionResultHolder.fail(stack);
        }
        ItemStack beforePoppet = stack.copy();
        ItemStack beforeNeedle = needle.copy();
        if (MinecraftForge.EVENT_BUS.post(new VoodooEvent(player, target))) {
            message(player, "protect");
            return InteractionResultHolder.fail(player.getItemInHand(hand));
        }
        // Revalidate both payments after the cancellable event. A listener can swap
        // either stack or change the target's world or PvP status.
        if (player.getItemInHand(hand) != stack
                || inventory.getItem(slot) != needle
                || !ItemStack.matches(stack, beforePoppet)
                || !ItemStack.matches(needle, beforeNeedle)
                || player.level != world
                || !player.isAlive()
                || target((ServerLevel) world, stack) != target
                || !allowed((ServerLevel) world, player, target)
                || !spend(stack, Kind.VOODOO, target.getUUID()))
            return InteractionResultHolder.fail(player.getItemInHand(hand));
        // Pay before damage: self-targeting can otherwise drop the unpaid inventory on death.
        needle.shrink(1);
        inventory.setChanged();
        target.hurt(net.minecraft.world.damagesource.DamageSource.indirectMagic(player, player), 2);
        // ServerPlayerGameMode writes this result back. Damage can already have
        // dropped the paid poppet or moved it to another slot.
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    /** Once per dropped entity, including across saving, so lava cannot drain a ward every tick. */
    public static boolean markLavaAttempt(net.minecraft.nbt.CompoundTag data) {
        if (data.getBoolean(LAVA_ATTEMPT)) return false;
        data.putBoolean(LAVA_ATTEMPT, true);
        return true;
    }

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity item) {
        if (!(item.level instanceof ServerLevel)
                || binding(item.getItem()) == null
                || item.getItem().getDamageValue() >= Kind.VOODOO.uses) return false;
        ServerLevel world = (ServerLevel) item.level;
        if (!world.getFluidState(item.blockPosition()).is(FluidTags.LAVA)
                && !world.getFluidState(item.blockPosition().below()).is(FluidTags.LAVA))
            return false;
        if (!markLavaAttempt(item.getPersistentData())) return false;
        LivingEntity target = target(world, item.getItem());
        if (target == null || target.fireImmune()) return false;
        Player caster =
                item.getThrower() == null
                        ? null
                        : world.getServer().getPlayerList().getPlayer(item.getThrower());
        if (allowed(world, caster, target)
                && !MinecraftForge.EVENT_BUS.post(
                        new VoodooEvent(caster, target, VoodooEvent.Action.LAVA)))
            target.setSecondsOnFire(30);
        return false; // Keep normal item ticking and lava destruction.
    }
}
