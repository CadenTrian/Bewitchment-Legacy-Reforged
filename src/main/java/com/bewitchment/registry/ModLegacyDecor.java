package com.bewitchment.registry;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.RegistryObject;
import java.util.*;
import java.util.function.Supplier;

/** Additional legacy building families, introduced as their ingredients become available. */
public final class ModLegacyDecor {
    public static final Map<String, RegistryObject<Block>> BLOCKS = new LinkedHashMap<>();
    private static BlockBehaviour.Properties stone() {
        return BlockBehaviour.Properties.copy(Blocks.STONE).requiresCorrectToolForDrops();
    }
    static {
        add("torchwood", () -> new com.bewitchment.block.MagicalPlantBlock(true));
        add("embergrass", () -> new com.bewitchment.block.MagicalPlantBlock(false));
        add("purifying_earth", com.bewitchment.block.PurifyingEarthBlock::new);
        for (String name : List.of("obsidian_witches_altar", "nether_brick_witches_altar", "coquina_witches_altar"))
            add(name, com.bewitchment.block.WitchesAltarBlock::new);
        add("scorned_brick_witches_altar", () -> new com.bewitchment.block.WitchesAltarBlock(stone().strength(25.2F, 1001)));
        add("embittered_brick_witches_altar", () -> new com.bewitchment.block.WitchesAltarBlock(stone().strength(1.5F, 30)));
        var embittered = add("embittered_bricks", () -> new Block(embittered()));
        add("cracked_embittered_bricks", () -> new Block(embittered()));
        add("chiseled_embittered_bricks", () -> new Block(embittered()));
        add("embittered_brick_stairs", () -> new StairBlock(() -> embittered.get().defaultBlockState(), embittered()));
        add("embittered_bricks_slab", () -> new SlabBlock(embittered()));
        add("embittered_brick_fence", () -> new FenceBlock(embittered()));
        add("embittered_brick_wall", () -> new WallBlock(stone().strength(1.5F, 30)));
        var ice = add("perpetual_ice", () -> new GlassBlock(ice()));
        add("perpetual_ice_stairs", () -> new StairBlock(() -> ice.get().defaultBlockState(), ice()));
        add("perpetual_ice_slab", () -> new SlabBlock(ice()));
        add("perpetual_ice_fence", () -> new FenceBlock(ice()));
        for (String name : List.of("greenwitch_fleece", "alchemists_fleece", "besmirched_fleece")) add(name, Fleece::new);
        for (String name : List.of("hedgewitches_carpet", "alchemists_carpet", "besmirched_carpet")) add(name, com.bewitchment.block.DecorativeCarpet::new);
        add("blue_ink_cap", com.bewitchment.block.BlueInkCapBlock::new);
        add("frostflower", com.bewitchment.block.FrostflowerBlock::new);
        // Legacy resin copies slime's properties, but has ordinary Block behavior.
        add("dragons_blood_resin_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.SLIME_BLOCK).noOcclusion()));
        var nethersteel = add("nethersteel", () -> new Block(metal()));
        for (String design : List.of("symbol", "bevel", "polished", "sentient", "pentacle", "pentagram", "skull", "eye", "watching_eye", "hellish", "watching_hellish"))
            add("nethersteel_" + design, () -> new Block(metal()));
        add("nethersteel_stairs", () -> new StairBlock(() -> nethersteel.get().defaultBlockState(), metal()));
        add("nethersteel_slab", () -> new SlabBlock(metal()));
        add("nethersteel_fence", () -> new FenceBlock(metal()));
        add("nethersteel_wall", () -> new WallBlock(metal()));
        for (String family : List.of("mossy_scorned", "crying_scorned", "despair", "ochre_despair")) {
            var base = add(family + "_bricks", () -> new Block(stone()));
            add(family + "_brick_stairs", () -> new StairBlock(() -> base.get().defaultBlockState(), stone()));
            add(family + "_brick_slab", () -> new SlabBlock(stone()));
            add(family + "_brick_fence", () -> new FenceBlock(stone()));
            add(family + "_brick_wall", () -> new WallBlock(stone()));
        }
    }
    private static BlockBehaviour.Properties metal() {
        return BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).strength(5, 30).requiresCorrectToolForDrops();
    }
    private static BlockBehaviour.Properties embittered() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.ICE)
                .sound(SoundType.STONE).strength(1.5F, 30).requiresCorrectToolForDrops();
    }
    // Plain glass/shapes retain ice properties without IceBlock's melting or water-on-break behavior.
    private static BlockBehaviour.Properties ice() {
        return BlockBehaviour.Properties.copy(Blocks.ICE).noOcclusion();
    }
    private static RegistryObject<Block> add(String name, Supplier<Block> factory) {
        var block = ModBlocks.BLOCKS.register(name, factory);
        BLOCKS.put(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
    public static void init() {}
    public static Block[] altarBlocks() {
        return java.util.stream.Stream.concat(java.util.stream.Stream.of(ModBlocks.STONE_WITCHES_ALTAR.get()),
                BLOCKS.values().stream().map(RegistryObject::get).filter(block -> block instanceof com.bewitchment.block.WitchesAltarBlock))
                .toArray(Block[]::new);
    }
    private static final class Fleece extends Block {
        Fleece() { super(Properties.copy(Blocks.WHITE_WOOL)); }
        @Override public int getFlammability(net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.BlockGetter world, net.minecraft.core.BlockPos pos, net.minecraft.core.Direction face) { return 60; }
        @Override public int getFireSpreadSpeed(net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.BlockGetter world, net.minecraft.core.BlockPos pos, net.minecraft.core.Direction face) { return 30; }
    }
    private ModLegacyDecor() {}
}
