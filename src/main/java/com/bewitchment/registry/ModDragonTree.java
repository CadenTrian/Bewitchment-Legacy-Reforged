package com.bewitchment.registry;
import net.minecraft.world.level.block.*;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.RegistryObject;
public final class ModDragonTree {
    public static final RegistryObject<Block> LEAVES = register("dragons_blood_leaves", () -> new LeavesBlock(Block.Properties.copy(Blocks.OAK_LEAVES)) {
        @Override public int getFlammability(net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.BlockGetter level, net.minecraft.core.BlockPos pos, net.minecraft.core.Direction face) { return 60; }
        @Override public int getFireSpreadSpeed(net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.BlockGetter level, net.minecraft.core.BlockPos pos, net.minecraft.core.Direction face) { return 30; }
    });
    public static final RegistryObject<Block> SAPLING = register("dragons_blood_sapling", () -> new SaplingBlock(new com.bewitchment.world.DragonTree.Grower(), Block.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> POTTED = ModBlocks.BLOCKS.register("potted_dragons_blood_sapling", () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, SAPLING, Block.Properties.copy(Blocks.POTTED_OAK_SAPLING)));
    private static RegistryObject<Block> register(String name, java.util.function.Supplier<Block> factory) {
        var block = ModBlocks.BLOCKS.register(name, factory);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(ModItems.TAB)));
        return block;
    }
    public static void init() {}
    public static void setup() {
        ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(SAPLING.getId(), POTTED);
        ComposterBlock.COMPOSTABLES.put(SAPLING.get().asItem(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(LEAVES.get().asItem(), 0.3F);
    }
    private ModDragonTree() {}
}