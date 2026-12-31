package com.bewitchment.machine;

import com.bewitchment.Bewitchment;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Block entity, menu, recipe type and serializer registrations. */
public final class ModMachines {
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<SiphoningFlowerTile>>
            SIPHONING_FLOWER;
    public static final DeferredRegister<net.minecraft.world.level.block.entity.BlockEntityType<?>>
            TILES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Bewitchment.MOD_ID);

    static {
        SIPHONING_FLOWER =
                TILES.register(
                        "siphoning_flower",
                        () ->
                                net.minecraft.world.level.block.entity.BlockEntityType.Builder.of(
                                                SiphoningFlowerTile::new,
                                                com.bewitchment.registry.ModSiphoningFlowers.FLOWERS
                                                        .values()
                                                        .stream()
                                                        .map(RegistryObject::get)
                                                        .toArray(
                                                                net.minecraft.world.level.block
                                                                                        .Block
                                                                                []
                                                                        ::new))
                                        .build(null));
    }

    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<PlacedItemTile>>
            PLACED_ITEM =
                    TILES.register(
                            "placed_item",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    PlacedItemTile::new,
                                                    com.bewitchment.registry.ModBlocks.PLACED_ITEM
                                                            .get())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<JuniperChestTile>>
            JUNIPER_CHEST =
                    TILES.register(
                            "juniper_chest",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    JuniperChestTile::new,
                                                    com.bewitchment.registry.ModBlocks.JUNIPER_CHEST
                                                            .get())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<AltarTile>>
            ALTAR =
                    TILES.register(
                            "witches_altar",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    AltarTile::new,
                                                    com.bewitchment.registry.ModLegacyDecor
                                                            .altarBlocks())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<OvenTile>>
            OVEN =
                    TILES.register(
                            "witches_oven",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    OvenTile::new,
                                                    com.bewitchment.registry.ModBlocks.WITCHES_OVEN
                                                            .get())
                                            .build(null));
    public static final DeferredRegister<net.minecraft.world.inventory.MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, Bewitchment.MOD_ID);
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<DistilleryTile>>
            DISTILLERY =
                    TILES.register(
                            "distillery",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    DistilleryTile::new,
                                                    com.bewitchment.registry.ModBlocks.DISTILLERY
                                                            .get())
                                            .build(null));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<DistilleryMenu>>
            DISTILLERY_MENU =
                    MENUS.register(
                            "distillery",
                            () ->
                                    net.minecraftforge.common.extensions.IForgeMenuType.create(
                                            (id, inv, buf) -> new DistilleryMenu(id, inv)));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<OvenMenu>> OVEN_MENU =
            MENUS.register(
                    "witches_oven",
                    () ->
                            net.minecraftforge.common.extensions.IForgeMenuType.create(
                                    (id, inventory, buffer) -> new OvenMenu(id, inventory)));
    public static final DeferredRegister<net.minecraft.world.item.crafting.RecipeType<?>> TYPES =
            DeferredRegister.create(
                    net.minecraft.core.Registry.RECIPE_TYPE_REGISTRY, Bewitchment.MOD_ID);
    public static final RegistryObject<
                    net.minecraft.world.item.crafting.RecipeType<DistilleryRecipe>>
            DISTILLERY_TYPE =
                    TYPES.register(
                            "distillery",
                            () ->
                                    new net.minecraft.world.item.crafting.RecipeType<>() {
                                        @Override
                                        public String toString() {
                                            return "bewitchment:distillery";
                                        }
                                    });
    public static final RegistryObject<net.minecraft.world.item.crafting.RecipeType<OvenRecipe>>
            OVEN_TYPE =
                    TYPES.register(
                            "oven",
                            () ->
                                    new net.minecraft.world.item.crafting.RecipeType<>() {
                                        @Override
                                        public String toString() {
                                            return "bewitchment:oven";
                                        }
                                    });
    public static final DeferredRegister<RecipeSerializer<?>> RECIPES =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, Bewitchment.MOD_ID);
    public static final RegistryObject<RecipeSerializer<LeonardsWandRecipe>> WAND_RECIPE =
            RECIPES.register(
                    "leonards_wand",
                    () ->
                            new net.minecraft.world.item.crafting.SimpleRecipeSerializer<>(
                                    LeonardsWandRecipe::new));
    public static final RegistryObject<RecipeSerializer<DistilleryRecipe>> DISTILLERY_RECIPE =
            RECIPES.register("distillery", DistilleryRecipe.Serializer::new);
    public static final RegistryObject<RecipeSerializer<JuniperKeyRecipe>> DUPLICATE_KEY_RECIPE =
            RECIPES.register(
                    "duplicate_key",
                    () ->
                            new net.minecraft.world.item.crafting.SimpleRecipeSerializer<>(
                                    id -> new JuniperKeyRecipe(id, true)));
    public static final RegistryObject<RecipeSerializer<JuniperKeyRecipe>> KEY_RING_RECIPE =
            RECIPES.register(
                    "juniper_key_ring",
                    () ->
                            new net.minecraft.world.item.crafting.SimpleRecipeSerializer<>(
                                    id -> new JuniperKeyRecipe(id, false)));
    public static final RegistryObject<RecipeSerializer<OvenRecipe>> OVEN_RECIPE =
            RECIPES.register("oven", OvenRecipe.Serializer::new);
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<PoppetShelfTile>>
            POPPET_SHELF =
                    TILES.register(
                            "poppet_shelf",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    PoppetShelfTile::new,
                                                    com
                                                            .bewitchment
                                                            .registry
                                                            .ModBlocks
                                                            .POPPET_SHELVES
                                                            .values()
                                                            .stream()
                                                            .map(RegistryObject::get)
                                                            .toArray(
                                                                    net.minecraft.world.level.block
                                                                                            .Block
                                                                                    []
                                                                            ::new))
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<DragonsBloodSigilTile>>
            DRAGONS_BLOOD_SIGIL =
                    TILES.register(
                            "dragons_blood_sigil",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    DragonsBloodSigilTile::new,
                                                    com.bewitchment.registry.ModDragonsBloodBuilding
                                                            .DOOR
                                                            .get(),
                                                    com.bewitchment.registry.ModDragonsBloodBuilding
                                                            .TRAPDOOR
                                                            .get())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<SigilTableTile>>
            SIGIL_TABLE =
                    TILES.register(
                            "sigil_table",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    SigilTableTile::new,
                                                    com.bewitchment.registry.ModBlocks.SIGIL_TABLE
                                                            .get())
                                            .build(null));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<SigilTableMenu>>
            SIGIL_TABLE_MENU =
                    MENUS.register(
                            "sigil_table",
                            () ->
                                    net.minecraftforge.common.extensions.IForgeMenuType.create(
                                            (id, inv, buf) -> new SigilTableMenu(id, inv)));
    public static final RegistryObject<net.minecraft.world.item.crafting.RecipeType<SigilRecipe>>
            SIGIL_TYPE = TYPES.register("sigil_table", () -> SigilRecipe.TYPE);
    public static final RegistryObject<RecipeSerializer<SigilRecipe>> SIGIL_RECIPE =
            RECIPES.register("sigil_table", SigilRecipe.Serializer::new);
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<DragonsBloodChestTile>>
            DRAGONS_BLOOD_CHEST =
                    TILES.register(
                            "dragons_blood_chest",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    DragonsBloodChestTile::new,
                                                    com.bewitchment.registry.ModDragonsBloodBuilding
                                                            .CHEST
                                                            .get())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<PlacedSigilTile>>
            PLACED_SIGIL =
                    TILES.register(
                            "sigil",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    PlacedSigilTile::new,
                                                    com.bewitchment.registry.ModBlocks.SIGIL.get())
                                            .build(null));
    public static final RegistryObject<net.minecraft.world.item.crafting.RecipeType<RitualRecipe>>
            RITUAL_TYPE = TYPES.register("ritual", () -> RitualRecipe.TYPE);
    public static final RegistryObject<RecipeSerializer<RitualRecipe>> RITUAL_RECIPE =
            RECIPES.register("ritual", RitualRecipe.Serializer::new);
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<StatueTile>>
            STATUE =
                    TILES.register(
                            "statue",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    StatueTile::new,
                                                    com.bewitchment.registry.ModStatues.BLOCKS
                                                            .values()
                                                            .stream()
                                                            .map(
                                                                    net.minecraftforge.registries
                                                                                    .RegistryObject
                                                                            ::get)
                                                            .toArray(
                                                                    net.minecraft.world.level.block
                                                                                            .Block
                                                                                    []
                                                                            ::new))
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<GlyphTile>>
            GLYPH =
                    TILES.register(
                            "glyph",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    GlyphTile::new,
                                                    com.bewitchment.registry.ModRituals.GLYPH.get())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<CauldronTile>>
            CAULDRON =
                    TILES.register(
                            "witches_cauldron",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    CauldronTile::new,
                                                    com.bewitchment.registry.ModBlocks
                                                            .WITCHES_CAULDRON
                                                            .get())
                                            .build(null));
    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<BrazierTile>>
            BRAZIER =
                    TILES.register(
                            "brazier",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    BrazierTile::new,
                                                    com.bewitchment.registry.ModBlocks.BRAZIER
                                                            .get())
                                            .build(null));
    public static final RegistryObject<net.minecraft.world.item.crafting.RecipeType<CauldronRecipe>>
            CAULDRON_TYPE = TYPES.register("cauldron", () -> CauldronRecipe.TYPE);
    public static final RegistryObject<net.minecraft.world.item.crafting.RecipeType<BrazierRecipe>>
            BRAZIER_TYPE = TYPES.register("brazier_curse", () -> BrazierRecipe.TYPE);
    public static final RegistryObject<net.minecraft.world.item.crafting.RecipeType<IncenseRecipe>>
            INCENSE_TYPE = TYPES.register("incense", () -> IncenseRecipe.TYPE);
    public static final RegistryObject<RecipeSerializer<CauldronRecipe>> CAULDRON_RECIPE =
            RECIPES.register("cauldron", CauldronRecipe.Serializer::new);
    public static final RegistryObject<RecipeSerializer<BrazierRecipe>> BRAZIER_RECIPE =
            RECIPES.register("brazier_curse", BrazierRecipe.Serializer::new);
    public static final RegistryObject<RecipeSerializer<IncenseRecipe>> INCENSE_RECIPE =
            RECIPES.register("incense", IncenseRecipe.Serializer::new);

    private ModMachines() {}

    public static final RegistryObject<
                    net.minecraft.world.level.block.entity.BlockEntityType<SpinningWheelTile>>
            SPINNING_WHEEL =
                    TILES.register(
                            "spinning_wheel",
                            () ->
                                    net.minecraft.world.level.block.entity.BlockEntityType.Builder
                                            .of(
                                                    SpinningWheelTile::new,
                                                    com.bewitchment.registry.ModBlocks
                                                            .SPINNING_WHEEL
                                                            .get())
                                            .build(null));
    public static final RegistryObject<net.minecraft.world.inventory.MenuType<SpinningWheelMenu>>
            SPINNING_WHEEL_MENU =
                    MENUS.register(
                            "spinning_wheel",
                            () ->
                                    net.minecraftforge.common.extensions.IForgeMenuType.create(
                                            (id, inv, buf) -> new SpinningWheelMenu(id, inv)));
    public static final RegistryObject<
                    net.minecraft.world.item.crafting.RecipeType<SpinningWheelRecipe>>
            SPINNING_WHEEL_TYPE =
                    TYPES.register(
                            "spinning_wheel",
                            () -> new net.minecraft.world.item.crafting.RecipeType<>() {});
    public static final RegistryObject<RecipeSerializer<SpinningWheelRecipe>>
            SPINNING_WHEEL_RECIPE =
                    RECIPES.register("spinning_wheel", SpinningWheelRecipe.Serializer::new);
}
