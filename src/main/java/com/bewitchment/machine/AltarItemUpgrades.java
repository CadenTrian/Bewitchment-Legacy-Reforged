package com.bewitchment.machine;

import net.minecraftforge.registries.ForgeRegistries;
import com.bewitchment.registry.ModItems;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;

import java.util.*;

/** Legacy values for items available in this port; tags permit compatible gem items. */
public final class AltarItemUpgrades {
    public enum Kind {
        CUP,
        PENTACLE,
        SWORD,
        WAND
    }

    public static final class Upgrade {
        public final Kind kind;
        public final int gain, bonus;
        public final double multiplier;

        Upgrade(Kind kind, int gain, double multiplier, int bonus) {
            this.kind = kind;
            this.gain = gain;
            this.multiplier = multiplier;
            this.bonus = bonus;
        }
    }

    private static final List<TagKey<Item>> STRONG =
            tags(
                    "gems/diamond",
                    "gems/emerald",
                    "gems/prismarine",
                    "gems/garnet",
                    "gems/amethyst",
                    "gems/psi",
                    "gems/life_crystal",
                    "gems/bloodstone",
                    "gems/nuummite",
                    "gems/tourmaline",
                    "gems/jasper",
                    "gems/tigers_eye",
                    "gems/malachite",
                    "gems/alexandrite",
                    "gems/moldavite");
    private static final List<TagKey<Item>> SIMPLE =
            tags(
                    "gems/quartz",
                    "gems/lapis",
                    "gems/opal",
                    "dusts/redstone",
                    "dusts/salt",
                    "gems/ruby",
                    "gems/sapphire",
                    "gems/peridot",
                    "gems/amber",
                    "gems/topaz",
                    "gems/aquamarine",
                    "fossils");

    private static List<TagKey<Item>> tags(String... names) {
        List<TagKey<Item>> result = new ArrayList<>();
        for (String name : names)
            result.add(ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", name)));
        return result;
    }

    public static void init() {}

    public static Upgrade get(ItemStack stack) {
        Item item = stack.getItem();
        if (item instanceof net.minecraft.world.item.BlockItem placed
                && placed.getBlock() instanceof com.bewitchment.block.StatueBlock statue
                && statue.idol) return new Upgrade(Kind.PENTACLE, 2, 1, 0);
        if (item == ModItems.FLYING_OINTMENT.get()) return new Upgrade(Kind.CUP, 1, 1.17, 0);
        if (item == ModItems.CLEAVER_SWORD.get()) return new Upgrade(Kind.SWORD, 0, 1.35, 0);
        if (item == ModItems.ATHAME.get()) return new Upgrade(Kind.SWORD, 0, 1.325, 0);
        if (item == ModItems.LEONARDS_WAND.get())
            return new Upgrade(Kind.WAND, 0, 1, (int) (64 * 1.56));
        if (item == ModItems.CADUCEUS.get()) return new Upgrade(Kind.WAND, 0, 1, (int) (64 * 1.78));
        if (item == ModItems.THYRSUS.get()) return new Upgrade(Kind.WAND, 0, 1, (int) (64 * 1.45));
        if (item == ModItems.GRIMOIRE_MAGIA.get()) return new Upgrade(Kind.PENTACLE, 2, 1, 0);
        if (item == ModItems.PENTACLE.get()) return new Upgrade(Kind.PENTACLE, 3, 1, 0);
        for (TagKey<Item> tag : STRONG)
            if (stack.is(tag)) return new Upgrade(Kind.PENTACLE, 2, 1, 0);
        for (TagKey<Item> tag : SIMPLE)
            if (stack.is(tag)) return new Upgrade(Kind.PENTACLE, 1, 1, 0);
        if (item == Items.GLASS_BOTTLE) return new Upgrade(Kind.CUP, 0, 1.05, 0);
        if (item == Items.BLAZE_ROD) return new Upgrade(Kind.WAND, 0, 1, (int) (64 * 1.2));
        double multiplier =
                item == Items.WOODEN_SWORD
                        ? 1.075
                        : item == Items.STONE_SWORD
                                ? 1.15
                                : item == Items.IRON_SWORD
                                        ? 1.225
                                        : item == Items.GOLDEN_SWORD
                                                ? 1.3
                                                : item == Items.DIAMOND_SWORD ? 1.325 : 0;
        ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
        if (ResourceLocation.fromNamespaceAndPath("bewitchment", "silver_sword").equals(id))
            multiplier = 1.3;
        if (ResourceLocation.fromNamespaceAndPath("bewitchment", "cold_iron_sword").equals(id))
            multiplier = 1.225;
        return multiplier > 0 ? new Upgrade(Kind.SWORD, 0, multiplier, 0) : null;
    }

    private AltarItemUpgrades() {}
}
