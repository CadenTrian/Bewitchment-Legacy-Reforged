package com.bewitchment.registry;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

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

/** Dragon blood building blocks using legacy registry IDs. */
public final class ModDragonsBloodBuilding {
    public static final RegistryObject<Block> STAIRS = register("dragons_blood_wood_stairs", () -> new StairBlock(() -> ModBlocks.DRAGONS_BLOOD_PLANKS.get().defaultBlockState(), props(Blocks.OAK_STAIRS)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> SLAB = register("dragons_blood_wood_slab", () -> new SlabBlock(props(Blocks.OAK_SLAB)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> FENCE = register("dragons_blood_fence", () -> new FenceBlock(props(Blocks.OAK_FENCE)) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> GATE = register("dragons_blood_fence_gate", () -> new FenceGateBlock(props(Blocks.OAK_FENCE_GATE), WoodType.OAK) {
        public int getFlammability(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 20); }
        public int getFireSpreadSpeed(BlockState s, BlockGetter w, BlockPos p, Direction d) { return dry(s, 5); }
    });
    public static final RegistryObject<Block> BUTTON = register("dragons_blood_button", () -> new ButtonBlock(props(Blocks.OAK_BUTTON), BlockSetType.OAK, 30, true));
    public static final RegistryObject<Block> PLATE = register("dragons_blood_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, props(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
    private static RegistryObject<Block> register(String name, Supplier<Block> factory) {
        var block = ModBlocks.BLOCKS.register(name, factory);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
    private static BlockBehaviour.Properties props(Block base) { return BlockBehaviour.Properties.copy(base); }
    private static int dry(BlockState state, int value) {
        return state.hasProperty(BlockStateProperties.WATERLOGGED) && state.getValue(BlockStateProperties.WATERLOGGED) ? 0 : value;
    }
    public static final RegistryObject<Block> DOOR = register("dragons_blood_door", com.bewitchment.block.DragonsBloodDoor::new);
    public static final RegistryObject<Block> TRAPDOOR = register("dragons_blood_trapdoor", com.bewitchment.block.DragonsBloodTrapdoor::new);
    public static final RegistryObject<Block> CHEST = register("dragons_blood_chest", com.bewitchment.block.DragonsBloodChestBlock::new);
    public static void init() {}
    private ModDragonsBloodBuilding() {}
}
