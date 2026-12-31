package com.bewitchment.registry;

import com.bewitchment.Bewitchment;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Bewitchment.MOD_ID);
    public static final RegistryObject<Block> SIGIL_TABLE =
            BLOCKS.register("sigil_table", com.bewitchment.block.SigilTableBlock::new);
    public static final RegistryObject<Block> SIGIL =
            BLOCKS.register("sigil", com.bewitchment.block.PlacedSigilBlock::new);
    public static final RegistryObject<Block> HELLFIRE =
            BLOCKS.register("hellfire", com.bewitchment.block.HellfireBlock::new);
    public static final RegistryObject<Block> FROSTFIRE =
            BLOCKS.register("frostfire", com.bewitchment.block.FrostfireBlock::new);
    public static final RegistryObject<Block> DRAGONS_BLOOD_WOOD =
            BLOCKS.register("dragons_blood_wood", com.bewitchment.block.DragonsBloodLog::new);
    public static final RegistryObject<Block> DRAGONS_BLOOD_PLANKS =
            BLOCKS.register(
                    "dragons_blood_planks",
                    () ->
                            new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)) {
                                @Override
                                public int getFlammability(
                                        net.minecraft.world.level.block.state.BlockState state,
                                        net.minecraft.world.level.BlockGetter level,
                                        net.minecraft.core.BlockPos pos,
                                        net.minecraft.core.Direction face) {
                                    return 20;
                                }

                                @Override
                                public int getFireSpreadSpeed(
                                        net.minecraft.world.level.block.state.BlockState state,
                                        net.minecraft.world.level.BlockGetter level,
                                        net.minecraft.core.BlockPos pos,
                                        net.minecraft.core.Direction face) {
                                    return 5;
                                }
                            });
    public static final RegistryObject<Block> POPPET_SHELF =
            BLOCKS.register("poppet_shelf_oak", com.bewitchment.block.PoppetShelfBlock::new);
    public static final java.util.Map<String, RegistryObject<Block>> POPPET_SHELVES = shelves();

    private static java.util.Map<String, RegistryObject<Block>> shelves() {
        var shelves = new java.util.LinkedHashMap<String, RegistryObject<Block>>();
        shelves.put("oak", POPPET_SHELF);
        for (String wood :
                new String[] {
                    "spruce",
                    "birch",
                    "jungle",
                    "acacia",
                    "dark_oak",
                    "elder",
                    "juniper",
                    "cypress",
                    "dragons_blood"
                }) {
            String name = "poppet_shelf_" + wood;
            RegistryObject<Block> block =
                    BLOCKS.register(name, com.bewitchment.block.PoppetShelfBlock::new);
            shelves.put(wood, block);
            ModItems.ITEMS.register(
                    name,
                    () -> new BlockItem(block.get(), new Item.Properties().tab(ModItems.TAB)));
        }
        return java.util.Collections.unmodifiableMap(shelves);
    }

    public static final RegistryObject<Block> SPINNING_WHEEL =
            BLOCKS.register("spinning_wheel", com.bewitchment.block.SpinningWheelBlock::new);
    public static final RegistryObject<Block> BLESSED_STONE =
            BLOCKS.register("blessed_stone", com.bewitchment.block.BlessedStoneBlock::new);
    public static final RegistryObject<Block> GOBLET = goblet("goblet", false);
    public static final RegistryObject<Block> FILLED_GOBLET = goblet("filled_goblet", true);

    private static RegistryObject<Block> goblet(String name, boolean filled) {
        RegistryObject<Block> block =
                BLOCKS.register(name, () -> new com.bewitchment.block.GobletBlock(filled));
        ModItems.ITEMS.register(
                name, () -> new BlockItem(block.get(), new Item.Properties().tab(ModItems.TAB)));
        return block;
    }

    public static final RegistryObject<Block> JUNIPER_CHEST =
            BLOCKS.register("juniper_chest", com.bewitchment.block.JuniperChestBlock::new);
    public static final RegistryObject<Block> PLACED_ITEM =
            BLOCKS.register("placed_item", com.bewitchment.block.PlacedItemBlock::new);
    public static final RegistryObject<Block> WITCHES_OVEN =
            BLOCKS.register("witches_oven", com.bewitchment.block.WitchesOvenBlock::new);
    public static final RegistryObject<Block> STONE_WITCHES_ALTAR =
            BLOCKS.register("stone_witches_altar", com.bewitchment.block.WitchesAltarBlock::new);
    public static final RegistryObject<Block> SPANISH_MOSS =
            BLOCKS.register(
                    "spanish_moss", () -> new com.bewitchment.block.SpanishMossBlock(false));
    public static final RegistryObject<Block> SPANISH_MOSS_END =
            BLOCKS.register(
                    "spanish_moss_end", () -> new com.bewitchment.block.SpanishMossBlock(true));
    public static final RegistryObject<Block> DISTILLERY =
            BLOCKS.register("distillery", com.bewitchment.block.DistilleryBlock::new);
    public static final RegistryObject<Block> CROP_GARLIC =
            BLOCKS.register(
                    "crop_garlic",
                    () -> new com.bewitchment.block.HerbCropBlock(ModItems.GARLIC_SEEDS));
    public static final RegistryObject<Block> CROP_WHITE_SAGE =
            BLOCKS.register(
                    "crop_white_sage",
                    () -> new com.bewitchment.block.HerbCropBlock(ModItems.WHITE_SAGE_SEEDS));
    public static final RegistryObject<Block> SALT_BARRIER =
            BLOCKS.register("salt_barrier", com.bewitchment.block.SaltBarrierBlock::new);
    public static final RegistryObject<Block> SALT_ORE =
            BLOCKS.register(
                    "salt_ore",
                    () ->
                            new net.minecraft.world.level.block.DropExperienceBlock(
                                    BlockBehaviour.Properties.copy(Blocks.COAL_ORE)
                                            .requiresCorrectToolForDrops(),
                                    net.minecraft.util.valueproviders.UniformInt.of(0, 2)));
    public static final RegistryObject<Block> BLOCK_OF_SALT =
            BLOCKS.register(
                    "block_of_salt",
                    () ->
                            new Block(
                                    BlockBehaviour.Properties.copy(Blocks.SAND)
                                            .strength(1, 3)
                                            .sound(
                                                    net.minecraft.world.level.block.SoundType
                                                            .SAND)));
    public static final RegistryObject<Block> SILVER_ORE = ore("silver_ore", false);
    public static final RegistryObject<Block> AMETHYST_ORE = ore("amethyst_ore", true);
    public static final RegistryObject<Block> GARNET_ORE = ore("garnet_ore", true);
    public static final RegistryObject<Block> OPAL_ORE = ore("opal_ore", true);
    public static final RegistryObject<Block> BLOCK_OF_SILVER =
            storage("block_of_silver", Blocks.IRON_BLOCK);
    public static final RegistryObject<Block> BLOCK_OF_COLD_IRON =
            storage("block_of_cold_iron", Blocks.IRON_BLOCK);
    public static final RegistryObject<Block> BLOCK_OF_AMETHYST =
            storage("block_of_amethyst", Blocks.DIAMOND_BLOCK);
    public static final RegistryObject<Block> BLOCK_OF_GARNET =
            storage("block_of_garnet", Blocks.DIAMOND_BLOCK);
    public static final RegistryObject<Block> BLOCK_OF_OPAL =
            storage("block_of_opal", Blocks.DIAMOND_BLOCK);

    static {
        for (String metal : new String[] {"silver", "cold_iron"}) {
            for (String design :
                    new String[] {
                        "symbol",
                        "bevel",
                        "sun",
                        "moon",
                        "cup",
                        "pentacle",
                        "sword",
                        "wand",
                        "pentagram"
                    }) {
                storage("block_of_" + metal + "_" + design, Blocks.IRON_BLOCK);
            }
        }
        storage("block_of_silver_old", Blocks.IRON_BLOCK);
    }

    private static RegistryObject<Block> storage(String name, Block base) {
        RegistryObject<Block> block =
                BLOCKS.register(
                        name,
                        () ->
                                new Block(
                                        BlockBehaviour.Properties.copy(base)
                                                .requiresCorrectToolForDrops()));
        ModItems.ITEMS.register(
                name, () -> new BlockItem(block.get(), new Item.Properties().tab(ModItems.TAB)));
        return block;
    }

    private static RegistryObject<Block> ore(String name, boolean gem) {
        RegistryObject<Block> block =
                BLOCKS.register(
                        name,
                        () -> {
                            var properties =
                                    BlockBehaviour.Properties.copy(Blocks.IRON_ORE)
                                            .requiresCorrectToolForDrops();
                            return gem
                                    ? new net.minecraft.world.level.block.DropExperienceBlock(
                                            properties,
                                            net.minecraft.util.valueproviders.UniformInt.of(3, 7))
                                    : new Block(properties);
                        });
        ModItems.ITEMS.register(
                name, () -> new BlockItem(block.get(), new Item.Properties().tab(ModItems.TAB)));
        return block;
    }

    public static final RegistryObject<Block> WITCHES_CAULDRON =
            BLOCKS.register("witches_cauldron", com.bewitchment.block.WitchesCauldronBlock::new);
    public static final RegistryObject<Block> BRAZIER =
            BLOCKS.register("brazier", com.bewitchment.block.BrazierBlock::new);
    public static final RegistryObject<Block> CRYSTAL_BALL =
            BLOCKS.register("crystal_ball", com.bewitchment.block.CrystalBallBlock::new);

    private ModBlocks() {}
}
