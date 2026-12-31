package com.bewitchment.potion;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

/** Shared vanilla color families; sandstone and masonry remain brew-specific. */
public final class ColorBrewRules {
    private static final String[] FAMILIES = {
        "wool",
        "carpet",
        "terracotta",
        "stained_glass",
        "stained_glass_pane",
        "concrete",
        "concrete_powder"
    };

    public static boolean colorArmor(ItemStack stack, DyeColor color) {
        if (stack.isEmpty()
                || !(stack.getItem() instanceof ArmorItem)
                || !(stack.getItem() instanceof DyeableLeatherItem)) return false;
        float[] rgb = color.getTextureDiffuseColors();
        int packed =
                Math.round(255 * rgb[0]) << 16
                        | Math.round(255 * rgb[1]) << 8
                        | Math.round(255 * rgb[2]);
        ((DyeableLeatherItem) stack.getItem()).setColor(stack, packed);
        return true;
    }

    @Nullable
    public static BlockState replacement(BlockState state, DyeColor color) {
        if (state.hasBlockEntity()) return null;
        Block block = state.getBlock();
        String family = null;
        if (block == Blocks.TERRACOTTA) family = "terracotta";
        else if (block == Blocks.GLASS) family = "stained_glass";
        else if (block == Blocks.GLASS_PANE) family = "stained_glass_pane";
        else {
            ResourceLocation id = ForgeRegistries.BLOCKS.getKey(block);
            if (id == null || !id.getNamespace().equals("minecraft")) return null;
            for (DyeColor from : DyeColor.values())
                for (String candidate : FAMILIES)
                    if (id.getPath().equals(from.getName() + "_" + candidate)) family = candidate;
        }
        if (family == null) return null;
        Block target =
                ForgeRegistries.BLOCKS.getValue(
                        ResourceLocation.fromNamespaceAndPath(
                                "minecraft", color.getName() + "_" + family));
        return target == null || target == Blocks.AIR || target == block
                ? null
                : SporeCloudRules.copyProperties(state, target.defaultBlockState());
    }

    private ColorBrewRules() {}
}
