package com.bewitchment.item;

import com.bewitchment.registry.ModItems;

import net.minecraft.world.effect.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;

import top.theillusivec4.curios.api.*;
import top.theillusivec4.curios.api.type.capability.*;

/** Legacy merchant accessories. Periodic power is spent once per equipped item type. */
public class LegacyAccessoryItem extends Item implements ICurioItem {
    public enum Kind {
        FORTUNE("fortunes_favor"),
        TRISKELION("triskelion"),
        SASH("gluttons_sash"),
        VAMPIRIC("vampiric_amulet"),
        HELLISH("hellish_bauble"),
        HECATE("hecates_visage"),
        GIRDLE("girdle_of_the_dryads");
        public final String id;

        Kind(String id) {
            this.id = id;
        }
    }

    public final Kind kind;

    public LegacyAccessoryItem(Kind kind) {
        super(new Properties().stacksTo(1).tab(ModItems.TAB));
        this.kind = kind;
    }

    @Override
    public boolean canEquipFromUse(SlotContext context, ItemStack stack) {
        return true;
    }

    @Override
    public boolean canUnequip(SlotContext context, ItemStack stack) {
        return context.entity() instanceof Player player && player.isCreative()
                || !EnchantmentHelper.hasBindingCurse(stack);
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment == Enchantments.BINDING_CURSE;
    }

    @Override
    public ICurio.SoundInfo getEquipSound(SlotContext context, ItemStack stack) {
        if (kind == Kind.HECATE)
            return new ICurio.SoundInfo(net.minecraft.sounds.SoundEvents.FIRECHARGE_USE, 1, 1);
        if (kind == Kind.GIRDLE)
            return new ICurio.SoundInfo(net.minecraft.sounds.SoundEvents.WOOD_STEP, .75F, 1.9F);
        if (kind == Kind.HELLISH)
            return new ICurio.SoundInfo(net.minecraft.sounds.SoundEvents.BLAZE_AMBIENT, .75F, 1.9F);
        return new ICurio.SoundInfo(net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_IRON, .75F, 1.9F);
    }

    @Override
    public void curioTick(SlotContext context, ItemStack stack) {
        var wearer = context.entity();
        if (context.cosmetic() || wearer.level.isClientSide || !(wearer instanceof Player player))
            return;
        if (!CuriosApi.getCuriosHelper()
                .findFirstCurio(wearer, this)
                .map(
                        r ->
                                r.slotContext().identifier().equals(context.identifier())
                                        && r.slotContext().index() == context.index())
                .orElse(false)) return;
        if (kind == Kind.GIRDLE
                && BarkArmor.canGrow(
                        stack,
                        player.level
                                .getBlockState(player.blockPosition().below())
                                .is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK),
                        player.getRandom().nextDouble())
                && GrimoireMagiaItem.drain(player, 20)) {
            BarkArmor.set(stack, BarkArmor.get(stack) + 1);
            player.addEffect(
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 10, false, false));
            player.level.playSound(
                    null,
                    player.blockPosition(),
                    net.minecraft.sounds.SoundEvents.CHORUS_FLOWER_GROW,
                    net.minecraft.sounds.SoundSource.PLAYERS,
                    1,
                    1);
        }
        applyPeriodic(player);
    }

    public void applyPeriodic(Player player) {
        if (player.level.isClientSide) return;
        long time = player.level.getGameTime();
        switch (kind) {
            case FORTUNE:
                if (time % 20 == 0 && !player.hasEffect(MobEffects.DIG_SPEED))
                    player.addEffect(
                            new MobEffectInstance(MobEffects.DIG_SPEED, 100, 0, false, false));
                break;
            case TRISKELION:
                if (time % 200 == 0 && GrimoireMagiaItem.drain(player, 1))
                    player.addEffect(
                            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 240, 0, false, false));
                break;
            case SASH:
                if (time % 20 == 0
                        && player.getFoodData().needsFood()
                        && GrimoireMagiaItem.drain(player, 5)) player.getFoodData().eat(1, 1);
                break;
            case HELLISH:
                if (player.tickCount % 40 == 0) player.removeEffect(MobEffects.CONFUSION);
                break;
            default:
                break;
        }
    }
}
