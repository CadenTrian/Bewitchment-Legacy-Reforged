package com.bewitchment.registry;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import java.util.function.Supplier;

/** Legacy cypress wood blocks and vanilla interactions. */
public final class ModCypress {
    public static final RegistryObject<Block> WOOD = register("cypress_wood", () -> new RotatedPillarBlock(props(Blocks.OAK_LOG)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> PLANKS = register("cypress_planks", () -> new Block(props(Blocks.OAK_PLANKS)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> LEAVES = register("cypress_leaves", () -> new LeavesBlock(props(Blocks.OAK_LEAVES)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 60); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 30); }
    });
    public static final RegistryObject<Block> SAPLING = register("cypress_sapling", () -> new SaplingBlock(new com.bewitchment.world.CypressGeneration.Grower(), props(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> STAIRS = register("cypress_wood_stairs", () -> new StairBlock(() -> PLANKS.get().defaultBlockState(), props(Blocks.OAK_STAIRS)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> SLAB = register("cypress_wood_slab", () -> new SlabBlock(props(Blocks.OAK_SLAB)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> FENCE = register("cypress_fence", () -> new FenceBlock(props(Blocks.OAK_FENCE)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> GATE = register("cypress_fence_gate", () -> new FenceGateBlock(props(Blocks.OAK_FENCE_GATE), WoodType.OAK) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> DOOR = register("cypress_door", () -> new DoorBlock(props(Blocks.OAK_DOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> TRAPDOOR = register("cypress_trapdoor", () -> new TrapDoorBlock(props(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));
    public static final RegistryObject<Block> BUTTON = register("cypress_button", () -> new ButtonBlock(props(Blocks.OAK_BUTTON), BlockSetType.OAK, 30, true));
    public static final RegistryObject<Block> PLATE = register("cypress_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, props(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    public static final RegistryObject<Block> POTTED = ModBlocks.BLOCKS.register("potted_cypress_sapling", () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, SAPLING, props(Blocks.POTTED_OAK_SAPLING)));
    private static RegistryObject<Block> register(String name, Supplier<Block> factory) {
        var block = ModBlocks.BLOCKS.register(name, factory);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
    private static BlockBehaviour.Properties props(Block base) { return BlockBehaviour.Properties.copy(base); }
    private static int dry(BlockState state, int value) {
        return state.hasProperty(BlockStateProperties.WATERLOGGED) && state.getValue(BlockStateProperties.WATERLOGGED) ? 0 : value;
    }
    public static void init() {}
    public static void setup() {
        ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(SAPLING.getId(), POTTED);
        ComposterBlock.COMPOSTABLES.put(SAPLING.get().asItem(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(LEAVES.get().asItem(), 0.3F);

    }
    private ModCypress() {}
}
