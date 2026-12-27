package com.bewitchment.registry;

import net.minecraft.world.level.block.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.RegistryObject;
import java.util.function.Supplier;

public final class ModCoquina {
    private static BlockBehaviour.Properties stone() { return BlockBehaviour.Properties.copy(Blocks.STONE).strength(5, 30).requiresCorrectToolForDrops(); }
    public static final RegistryObject<Block> RAW = add("coquina", () -> new Block(stone()));
    public static final RegistryObject<Block> BRICKS = add("coquina_bricks", () -> new Block(stone()));
    public static final RegistryObject<Block> CHISELED = add("chiseled_coquina", () -> new Block(stone()));
    public static final RegistryObject<Block> STAIRS = add("coquina_stairs", () -> new StairBlock(() -> RAW.get().defaultBlockState(), stone()));
    public static final RegistryObject<Block> SLAB = add("coquina_slab", () -> new SlabBlock(stone()));
    public static final RegistryObject<Block> WALL = add("coquina_wall", () -> new WallBlock(stone()));
    public static final RegistryObject<Block> FENCE = add("coquina_fence", () -> new FenceBlock(stone()));
    public static final RegistryObject<Block> BRICK_STAIRS = add("coquina_brick_stairs", () -> new StairBlock(() -> BRICKS.get().defaultBlockState(), stone()));
    public static final RegistryObject<Block> BRICK_SLAB = add("coquina_brick_slab", () -> new SlabBlock(stone()));
    public static final RegistryObject<Block> BRICK_WALL = add("coquina_brick_wall", () -> new WallBlock(stone()));
    public static final RegistryObject<Block> BRICK_FENCE = add("coquina_brick_fence", () -> new FenceBlock(stone()));
    private static RegistryObject<Block> add(String name, Supplier<Block> factory) {
        RegistryObject<Block> block = ModBlocks.BLOCKS.register(name, factory);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(ModItems.TAB)));
        return block;
    }
    public static final RegistryObject<Block> SMOOTH = add("coquina_smooth", () -> new Block(stone()));
    public static final RegistryObject<Block> SHELL = add("coquina_shell", () -> new Block(stone()));
    public static void init() {}
    private ModCoquina() {}
}
