package com.bewitchment.machine;

import com.bewitchment.api.event.WitchesCauldronEvent.*;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

import java.util.*;
import java.util.function.Predicate;

/** Preparation only: event cancellation never starts or drains a batch. */
public final class BrewHooks {
    public static final class Prepared {
        public final ItemStack potion;
        public final int bottles;

        Prepared(ItemStack potion, int bottles) {
            this.potion = potion.copy();
            this.bottles = bottles;
        }
    }

    public static Prepared prepare(
            CauldronTile cauldron,
            Player player,
            List<ItemStack> ingredients,
            boolean alchemist,
            int leonards) {
        return prepare(
                cauldron,
                player,
                ingredients,
                alchemist,
                leonards,
                event -> MinecraftForge.EVENT_BUS.post(event));
    }

    static Prepared prepare(
            CauldronTile cauldron,
            Player player,
            List<ItemStack> ingredients,
            boolean alchemist,
            int leonards,
            Predicate<Event> post) {
        CreatePotionEvent create =
                new CreatePotionEvent(
                        cauldron, player, BrewPlan.bottles(alchemist, leonards), alchemist);
        create.setAllowHigher(leonards > 0);
        if (post.test(create) || create.getBottles() <= 0) return null;
        BrewPlan plan =
                BrewIngredients.plan(
                        ingredients, create.isBoosted(), create.allowsHigher() ? 1 : 0);
        if (plan.effects().isEmpty()) return null;
        PotionCreatedEvent created =
                new PotionCreatedEvent(
                        cauldron, create.getUser(), create.getBottles(), plan.potion());
        if (post.test(created) || !valid(created.getPotionStack(), created.getBottles()))
            return null;
        ItemStack result = created.getPotionStack().copy();
        result.getOrCreateTag().putBoolean("bewitchment_brew", true);
        return new Prepared(result, created.getBottles());
    }

    public static boolean valid(ItemStack potion, int bottles) {
        return potion != null
                && !potion.isEmpty()
                && potion.getItem() instanceof PotionItem
                && potion.getCount() == 1
                && bottles > 0;
    }

    private BrewHooks() {}
}
