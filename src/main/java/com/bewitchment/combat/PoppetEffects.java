package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.PoppetItem;
import com.bewitchment.item.PoppetItem.Kind;
import com.bewitchment.machine.PoppetShelfNetwork;
import com.bewitchment.registry.ModEntityTags;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class PoppetEffects {
    private static final ThreadLocal<Set<Mob>> DISARMING = ThreadLocal.withInitial(HashSet::new);

    public static boolean spend(Player player, Kind kind) {
        var payment = prepareCharge(player, kind);
        return payment != null && payment.getAsBoolean();
    }

    @Nullable
    private static BooleanSupplier prepareCharge(Player player, Kind kind) {
        if (player.level().isClientSide) return null;
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (!PoppetItem.usable(stack, kind, player.getUUID())) continue;
            int selected = slot;
            ItemStack before = stack.copy();
            return () -> {
                if (player.getInventory().getItem(selected) != stack
                        || !ItemStack.matches(stack, before)
                        || !PoppetItem.spend(stack, kind, player.getUUID())) return false;
                if (stack.isEmpty()) player.playSound(SoundEvents.ITEM_BREAK, 1, 1);
                player.getInventory().setChanged();
                return true;
            };
        }
        return PoppetShelfNetwork.prepareCharge(player, kind);
    }

    private static void disarm(Player player, Mob mob) {
        ItemStack held = mob.getMainHandItem();
        if (held.isEmpty() || mob.isRemoved()) return;
        var payment = prepareCharge(player, Kind.CLUMSY);
        if (payment == null) return;
        Set<Mob> active = DISARMING.get();
        if (!active.add(mob)) return;
        try {
            var captures = mob.captureDrops();
            var before = held.copy();
            // Forge returns an item entity even when another mod cancels its insertion.
            var drop = mob.spawnAtLocation(held.copy());
            if (drop == null) return;
            boolean accepted = false;
            try {
                if (drop.isRemoved()
                        || !(drop.isAddedToWorld() || captures != null && captures.contains(drop))
                        || mob.isRemoved()
                        || player.isRemoved()
                        || mob.level() != player.level()
                        || mob.getMainHandItem() != held
                        || !ItemStack.matches(held, before)
                        || !payment.getAsBoolean()) return;
                accepted = true;
                mob.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
                mob.playSound(SoundEvents.PLAYER_BIG_FALL, 2, 1);
            } finally {
                // A listener may have replaced the hand, poppet or shelf. Withdraw only our
                // provisional drop.
                if (!accepted) {
                    if (captures != null) captures.remove(drop);
                    drop.discard();
                }
            }
        } finally {
            active.remove(mob);
            if (active.isEmpty()) DISARMING.remove();
        }
    }

    public static Kind protection(DamageSource source) {
        if (source == null) return null;
        if (source.is(DamageTypes.FALL)) return Kind.EARTH;
        if (source.is(DamageTypes.ON_FIRE) || source.is(DamageTypes.IN_FIRE)) return Kind.FLAME;
        if (source.is(DamageTypes.STARVE)) return Kind.HUNGER;
        if (source.is(DamageTypes.DROWN)) return Kind.WATER;
        return null;
    }

    public static float protectedDamage(Kind kind, float amount) {
        if (kind == Kind.EARTH) return amount / 4;
        if (kind == Kind.FLAME || kind == Kind.SPIRIT) return amount * 0.6F;
        if (kind == Kind.HUNGER || kind == Kind.WATER) return 0;
        return amount;
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void damage(LivingDamageEvent event) {
        if (event.isCanceled()
                || !(event.getEntity() instanceof Player)
                || event.getEntity().level().isClientSide
                || !Float.isFinite(event.getAmount())
                || event.getAmount() <= 0) return;
        Player player = (Player) event.getEntity();
        Kind protection = protection(event.getSource());
        if (protection != null && spend(player, protection)) {
            event.setAmount(protectedDamage(protection, event.getAmount()));
            if (protection == Kind.HUNGER)
                player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 100, 1));
            if (protection == Kind.WATER) {
                player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 200));
                event.setCanceled(true);
            }
        }
        Entity source = event.getSource().getEntity();
        if (source instanceof Mob) {
            Mob mob = (Mob) source;
            if (spend(player, Kind.BINDING)) {
                mob.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 500, 2));
                mob.playSound(SoundEvents.LEASH_KNOT_PLACE, 5, 1);
            }
            disarm(player, mob);
            // Unlike the legacy handler, unrelated creatures do not waste Spirit's Bane charges.
            if (mob.getType().is(ModEntityTags.SPIRITS) && spend(player, Kind.SPIRIT)) {
                event.setAmount(protectedDamage(Kind.SPIRIT, event.getAmount()));
                player.playSound(SoundEvents.ENDER_DRAGON_GROWL, 2, 1);
            }
        } else if (source instanceof Player && spend(player, Kind.WASTING)) {
            // The original cast to EntityLiving crashed on player attackers.
            ((Player) source).addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 1));
            source.playSound(SoundEvents.ZOMBIE_AMBIENT, 2, 1);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void voodoo(com.bewitchment.api.event.VoodooEvent event) {
        if (event.isCanceled() || event.getTarget().level().isClientSide) return;
        boolean protectedTarget =
                event.getTarget() instanceof Player
                        ? spend((Player) event.getTarget(), Kind.VOODOO_PROTECTION)
                        : PoppetShelfNetwork.spend(event.getTarget(), Kind.VOODOO_PROTECTION);
        if (protectedTarget) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void death(LivingDeathEvent event) {
        if (event.isCanceled()
                || !(event.getEntity() instanceof Player)
                || event.getEntity().level().isClientSide) return;
        Player player = (Player) event.getEntity();
        if (spend(player, Kind.DEATH)) {
            event.setCanceled(true);
            player.setHealth(Math.min(4, player.getMaxHealth()));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1000, 1));
            player.playSound(SoundEvents.EVOKER_CAST_SPELL, 2, 1);
        }
    }

    private PoppetEffects() {}
}
