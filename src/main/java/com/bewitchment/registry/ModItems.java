package com.bewitchment.registry;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.GrimoireMagiaItem;
import com.bewitchment.item.KillContractItem;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Bewitchment.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Bewitchment.MOD_ID);
    public static final RegistryObject<CreativeModeTab> TAB =
            TABS.register(Bewitchment.MOD_ID, () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.bewitchment"))
                    .icon(() -> new ItemStack(ModItems.SILVER_INGOT.get()))
                    .displayItems((parameters, output) -> addCreativeItems(output))
                    .build());

    private static void addCreativeItems(CreativeModeTab.Output output) {
        for (var entry : ITEMS.getEntries()) {
            Item item = entry.get();
            if (item == ModBrooms.HIDDEN_BAT.get()) continue;
            if (item instanceof KillContractItem contract) contract.addCreativeStacks(output);
            else if (item instanceof GrimoireMagiaItem grimoire) grimoire.addCreativeStacks(output);
            else output.accept(item);
        }
    }

    public static final RegistryObject<Item> STEW_OF_THE_GROTESQUE =
            ITEMS.register("stew_of_the_grotesque", com.bewitchment.item.GrotesqueStewItem::new);
    public static final RegistryObject<Item> HELLHOUND_HORN = material("hellhound_horn");
    public static final RegistryObject<Item> ADDERS_FORK = material("adders_fork");
    public static final RegistryObject<Item> CADUCEUS =
            ITEMS.register("caduceus", com.bewitchment.item.CaduceusItem::new);
    public static final RegistryObject<Item> DEMON_HEART = material("demon_heart");
    public static final RegistryObject<Item> SNAKE_VENOM =
            ITEMS.register(
                    "snake_venom",
                    () ->
                            new Item(
                                    new Item.Properties()
                                            .craftRemainder(
                                                    net.minecraft.world.item.Items.GLASS_BOTTLE)));
    public static final RegistryObject<Item> BOX_OF_SEALED_EVIL =
            ITEMS.register("box_of_sealed_evil", com.bewitchment.item.SealedEvilBoxItem::new);
    public static final RegistryObject<Item> CONTRACT =
            ITEMS.register("contract", com.bewitchment.item.KillContractItem::new);
    public static final RegistryObject<Item> SIGIL_TABLE =
            ITEMS.register(
                    "sigil_table",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.SIGIL_TABLE.get(), new Item.Properties()));
    public static final RegistryObject<Item> SILVER_INGOT = material("silver_ingot");
    public static final RegistryObject<Item> GOLDEN_THREAD = material("golden_thread");
    public static final RegistryObject<Item> SPIRIT_STRING = material("spirit_string");
    public static final RegistryObject<Item> TOE_OF_FROG = material("toe_of_frog");
    public static final RegistryObject<Item> BOTTLED_HELLFIRE =
            ITEMS.register(
                    "bottled_hellfire",
                    () ->
                            new com.bewitchment.item.BottledHellfireItem(
                                    ModBlocks.HELLFIRE.get(),
                                    new Item.Properties()
                                            .craftRemainder(
                                                    net.minecraft.world.item.Items.GLASS_BOTTLE)));
    public static final RegistryObject<Item> BOTTLED_FROSTFIRE =
            ITEMS.register(
                    "bottled_frostfire",
                    () ->
                            new com.bewitchment.item.BottledFrostfireItem(
                                    ModBlocks.FROSTFIRE.get(),
                                    new Item.Properties()
                                            .craftRemainder(
                                                    net.minecraft.world.item.Items.GLASS_BOTTLE)));
    public static final RegistryObject<Item> DRAGONS_BLOOD_WOOD =
            ITEMS.register(
                    "dragons_blood_wood",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.DRAGONS_BLOOD_WOOD.get(),
                                    new Item.Properties()));
    public static final RegistryObject<Item> DRAGONS_BLOOD_PLANKS =
            ITEMS.register(
                    "dragons_blood_planks",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.DRAGONS_BLOOD_PLANKS.get(),
                                    new Item.Properties()));
    public static final RegistryObject<Item> POPPET_SHELF =
            ITEMS.register(
                    "poppet_shelf_oak",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.POPPET_SHELF.get(), new Item.Properties()));
    public static final RegistryObject<Item> VOODOO_PROTECTION_POPPET =
            ITEMS.register(
                    "poppet_voodooprotection",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.VOODOO_PROTECTION));
    public static final RegistryObject<Item> VOODOO_POPPET =
            ITEMS.register("poppet_voodoo", com.bewitchment.item.VoodooPoppetItem::new);
    public static final RegistryObject<Item> VAMPIRIC_POPPET =
            ITEMS.register(
                    "poppet_vampiric",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.VAMPIRIC));
    public static final RegistryObject<Item> TOOL_POPPET =
            ITEMS.register(
                    "poppet_tool",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.TOOL));
    public static final RegistryObject<Item> SPIRIT_POPPET =
            ITEMS.register(
                    "poppet_spiritbane",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.SPIRIT));
    public static final RegistryObject<Item> WASTING_POPPET =
            ITEMS.register(
                    "poppet_wasting",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.WASTING));
    public static final RegistryObject<Item> CLUMSY_POPPET =
            ITEMS.register(
                    "poppet_clumsy",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.CLUMSY));
    public static final RegistryObject<Item> BINDING_POPPET =
            ITEMS.register(
                    "poppet_binding",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.BINDING));
    public static final RegistryObject<Item> DEATH_POPPET =
            ITEMS.register(
                    "poppet_deathprotection",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.DEATH));
    public static final RegistryObject<Item> WATER_POPPET =
            ITEMS.register(
                    "poppet_waterprotection",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.WATER));
    public static final RegistryObject<Item> HUNGER_POPPET =
            ITEMS.register(
                    "poppet_hungerprotection",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.HUNGER));
    public static final RegistryObject<Item> FLAME_POPPET =
            ITEMS.register(
                    "poppet_flameprotection",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.FLAME));
    public static final RegistryObject<Item> EARTH_POPPET =
            ITEMS.register(
                    "poppet_earthprotection",
                    () ->
                            new com.bewitchment.item.PoppetItem(
                                    com.bewitchment.item.PoppetItem.Kind.EARTH));
    public static final RegistryObject<Item> POPPET = material("poppet");
    public static final RegistryObject<Item> PURE_FILAMENT = material("pure_filament");
    public static final RegistryObject<Item> NAZAR =
            ITEMS.register("nazar", com.bewitchment.item.NazarItem::new);
    public static final RegistryObject<Item> TOKEN_OF_REMEDIES =
            ITEMS.register("token_of_remedies", com.bewitchment.item.TokenOfRemediesItem::new);
    public static final RegistryObject<Item> HORSESHOE =
            ITEMS.register("horseshoe", com.bewitchment.item.HorseshoeItem::new);
    public static final RegistryObject<Item> JUNIPER_TEA =
            ITEMS.register("juniper_tea", () -> new com.bewitchment.item.BottledFoodItem(true));
    public static final RegistryObject<Item> ELDERBERRY_JELLY =
            ITEMS.register(
                    "elderberry_jelly", () -> new com.bewitchment.item.BottledFoodItem(false));
    public static final RegistryObject<Item> BROOM =
            ITEMS.register("broom", () -> new com.bewitchment.item.BroomItem(null));
    public static final RegistryObject<Item> WITCHES_CAULDRON =
            machine("witches_cauldron", ModBlocks.WITCHES_CAULDRON);
    public static final RegistryObject<Item> BRAZIER = machine("brazier", ModBlocks.BRAZIER);
    public static final RegistryObject<Item> CRYSTAL_BALL =
            machine("crystal_ball", ModBlocks.CRYSTAL_BALL);

    private static RegistryObject<Item> machine(
            String name, RegistryObject<net.minecraft.world.level.block.Block> block) {
        return ITEMS.register(
                name,
                () ->
                        new net.minecraft.world.item.BlockItem(
                                block.get(), new Item.Properties()));
    }

    public static final RegistryObject<Item> FLYING_OINTMENT = material("flying_ointment");
    public static final RegistryObject<Item> WAYSTONE =
            ITEMS.register("waystone", com.bewitchment.item.WaystoneItem::new);
    public static final RegistryObject<Item> TAGLOCK =
            ITEMS.register("taglock", com.bewitchment.item.TaglockItem::new);
    public static final RegistryObject<Item> SPANISH_MOSS =
            ITEMS.register(
                    "spanish_moss",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.SPANISH_MOSS.get(), new Item.Properties()));
    public static final RegistryObject<Item> DIABOLICAL_VEIN = material("diabolical_vein");
    public static final RegistryObject<Item> SANGUINE_CLOTH = material("sanguine_cloth");
    public static final RegistryObject<Item> WITCHES_STITCHING = material("witches_stitching");
    public static final RegistryObject<Item> SPINNING_WHEEL =
            ITEMS.register(
                    "spinning_wheel",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.SPINNING_WHEEL.get(),
                                    new Item.Properties()));
    public static final RegistryObject<Item> BLESSED_STONE =
            ITEMS.register(
                    "blessed_stone",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.BLESSED_STONE.get(), new Item.Properties()));
    public static final RegistryObject<Item> JUNIPER_KEY =
            ITEMS.register("juniper_key", () -> new com.bewitchment.item.JuniperKeyItem(false));
    public static final RegistryObject<Item> BASTARDS_GRIMOIRE =
            ITEMS.register("bastards_grimoire", com.bewitchment.item.BastardsGrimoireItem::new);
    public static final RegistryObject<Item> CLEAVER_SWORD =
            ITEMS.register("cleaver_sword", com.bewitchment.item.CleaverSwordItem::new);
    public static final RegistryObject<Item> GRIMOIRE_MAGIA =
            ITEMS.register("grimoire_magia", com.bewitchment.item.GrimoireMagiaItem::new);
    public static final RegistryObject<Item> SKELETON_KEY =
            ITEMS.register("skeleton_key", com.bewitchment.item.SkeletonKeyItem::new);
    public static final RegistryObject<Item> THYRSUS =
            ITEMS.register("thyrsus", com.bewitchment.item.ThyrsusItem::new);
    public static final RegistryObject<Item> LEONARDS_WAND =
            ITEMS.register("leonards_wand", com.bewitchment.item.LeonardsWandItem::new);
    public static final RegistryObject<Item> ATHAME =
            ITEMS.register("athame", com.bewitchment.item.AthameItem::new);
    public static final RegistryObject<Item> BOLINE =
            ITEMS.register("boline", com.bewitchment.item.BolineItem::new);
    public static final RegistryObject<Item> BOTTLE_OF_BLOOD =
            ITEMS.register("bottle_of_blood", com.bewitchment.item.BloodBottleItem::new);
    public static final RegistryObject<Item> HEART =
            ITEMS.register(
                    "heart",
                    () ->
                            new Item(
                                    new Item.Properties()
                                            .food(
                                                    new net.minecraft.world.food.FoodProperties
                                                                    .Builder()
                                                            .nutrition(8)
                                                            .saturationMod(.8F)
                                                            .meat()
                                                            .alwaysEat()
                                                            .effect(
                                                                    () ->
                                                                            new net.minecraft.world
                                                                                    .effect
                                                                                    .MobEffectInstance(
                                                                                    net.minecraft
                                                                                            .world
                                                                                            .effect
                                                                                            .MobEffects
                                                                                            .CONFUSION,
                                                                                    750,
                                                                                    3),
                                                                    1)
                                                            .effect(
                                                                    () ->
                                                                            new net.minecraft.world
                                                                                    .effect
                                                                                    .MobEffectInstance(
                                                                                    net.minecraft
                                                                                            .world
                                                                                            .effect
                                                                                            .MobEffects
                                                                                            .HUNGER,
                                                                                    750,
                                                                                    3),
                                                                    1)
                                                            .build())));
    public static final RegistryObject<Item> SPECTRAL_DUST = material("spectral_dust");
    public static final RegistryObject<Item> HOOF = material("hoof");
    public static final RegistryObject<Item> TONGUE_OF_DOG = material("tongue_of_dog");
    public static final RegistryObject<Item> EYE_OF_OLD = material("eye_of_old");
    public static final RegistryObject<Item> JUNIPER_CHEST =
            ITEMS.register(
                    "juniper_chest",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.JUNIPER_CHEST.get(), new Item.Properties()));
    public static final RegistryObject<Item> JUNIPER_KEY_RING =
            ITEMS.register("juniper_key_ring", () -> new com.bewitchment.item.JuniperKeyItem(true));
    public static final RegistryObject<Item> JUNIPER_BERRIES =
            ITEMS.register(
                    "juniper_berries",
                    () ->
                            new Item(
                                    new Item.Properties()
                                            .food(
                                                    new net.minecraft.world.food.FoodProperties
                                                                    .Builder()
                                                            .nutrition(1)
                                                            .saturationMod(0.5F)
                                                            .build())));
    public static final RegistryObject<Item> COLD_IRON_INGOT = material("cold_iron_ingot");
    public static final RegistryObject<Item> SILVER_NUGGET = material("silver_nugget");
    public static final RegistryObject<Item> COLD_IRON_NUGGET = material("cold_iron_nugget");
    public static final RegistryObject<Item> SILVER_PLATE = material("silver_plate");
    public static final RegistryObject<Item> COLD_IRON_PLATE = material("cold_iron_plate");
    public static final RegistryObject<Item> AMETHYST = material("amethyst");
    public static final RegistryObject<Item> GARNET = material("garnet");
    public static final RegistryObject<Item> OPAL = material("opal");
    public static final RegistryObject<Item> DISTILLERY =
            ITEMS.register(
                    "distillery",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.DISTILLERY.get(), new Item.Properties()));
    public static final RegistryObject<Item> STONE_WITCHES_ALTAR =
            ITEMS.register(
                    "stone_witches_altar",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.STONE_WITCHES_ALTAR.get(),
                                    new Item.Properties()));
    public static final RegistryObject<Item> WITCHES_OVEN =
            ITEMS.register(
                    "witches_oven",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.WITCHES_OVEN.get(), new Item.Properties()));
    public static final RegistryObject<Item> TALLOW = material("tallow");
    public static final RegistryObject<Item> ECTOPLASM = material("ectoplasm");
    public static final RegistryObject<Item> DIMENSIONAL_SAND = material("dimensional_sand");
    public static final RegistryObject<Item> OAK_APPLE_GALL = material("oak_apple_gall");
    public static final RegistryObject<Item> IRON_GALL_INK =
            ITEMS.register(
                    "iron_gall_ink",
                    () ->
                            new com.bewitchment.item.LegacyDyeItem(
                                    () -> net.minecraft.world.item.Items.BLACK_DYE));
    public static final RegistryObject<Item> INK_CAP_DYE =
            ITEMS.register(
                    "ink_cap_dye",
                    () ->
                            new com.bewitchment.item.LegacyDyeItem(
                                    () -> net.minecraft.world.item.Items.BLUE_DYE));
    public static final RegistryObject<Item> CATECHU_BROWN =
            ITEMS.register(
                    "catechu_brown",
                    () ->
                            new com.bewitchment.item.LegacyDyeItem(
                                    () -> net.minecraft.world.item.Items.BROWN_DYE));
    public static final RegistryObject<Item> DRAGONS_BLOOD_RESIN =
            ITEMS.register(
                    "dragons_blood_resin",
                    () ->
                            new com.bewitchment.item.LegacyDyeItem(
                                    () -> net.minecraft.world.item.Items.RED_DYE));
    public static final RegistryObject<Item> OWLETS_WING = material("owlets_wing");
    public static final RegistryObject<Item> LIZARD_LEG = material("lizard_leg");
    public static final RegistryObject<Item> RAVENS_FEATHER = material("ravens_feather");
    public static final RegistryObject<Item> SILVER_ARROW =
            ITEMS.register("silver_arrow", () -> new com.bewitchment.item.MetalArrowItem(false));
    public static final RegistryObject<Item> COLD_IRON_ARROW =
            ITEMS.register("cold_iron_arrow", () -> new com.bewitchment.item.MetalArrowItem(true));
    public static final RegistryObject<Item> UNFIRED_JAR = material("unfired_jar");
    public static final RegistryObject<Item> EMPTY_JAR = material("empty_jar");
    public static final RegistryObject<Item> GARLIC_BREAD =
            ITEMS.register(
                    "garlic_bread",
                    () ->
                            new Item(
                                    new Item.Properties()
                                            .food(
                                                    new net.minecraft.world.food.FoodProperties
                                                                    .Builder()
                                                            .nutrition(7)
                                                            .saturationMod(0.8F)
                                                            .build())));
    public static final RegistryObject<Item> GARLIC_GRILLED =
            ITEMS.register(
                    "garlic_grilled",
                    () ->
                            new Item(
                                    new Item.Properties()
                                            .food(
                                                    new net.minecraft.world.food.FoodProperties
                                                                    .Builder()
                                                            .nutrition(4)
                                                            .saturationMod(0.5F)
                                                            .build())));
    public static final RegistryObject<Item> GARLIC =
            ITEMS.register(
                    "garlic",
                    () ->
                            new Item(
                                    new Item.Properties()
                                            .food(
                                                    new net.minecraft.world.food.FoodProperties
                                                                    .Builder()
                                                            .nutrition(2)
                                                            .saturationMod(0.2F)
                                                            .build())));
    public static final RegistryObject<Item> WHITE_SAGE = material("white_sage");
    public static final RegistryObject<Item> GARLIC_SEEDS =
            ITEMS.register(
                    "garlic_seeds",
                    () ->
                            new net.minecraft.world.item.ItemNameBlockItem(
                                    ModBlocks.CROP_GARLIC.get(), new Item.Properties()));
    public static final RegistryObject<Item> WHITE_SAGE_SEEDS =
            ITEMS.register(
                    "white_sage_seeds",
                    () ->
                            new net.minecraft.world.item.ItemNameBlockItem(
                                    ModBlocks.CROP_WHITE_SAGE.get(),
                                    new Item.Properties()));
    public static final RegistryObject<Item> SALT =
            ITEMS.register(
                    "salt",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.SALT_BARRIER.get(), new Item.Properties()) {
                                @Override
                                public String getDescriptionId() {
                                    return "item.bewitchment.salt";
                                }
                            });
    public static final RegistryObject<Item> SALT_ORE =
            ITEMS.register(
                    "salt_ore",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.SALT_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> BLOCK_OF_SALT =
            ITEMS.register(
                    "block_of_salt",
                    () ->
                            new net.minecraft.world.item.BlockItem(
                                    ModBlocks.BLOCK_OF_SALT.get(), new Item.Properties()));

    public static final RegistryObject<Item> OAK_SPIRIT = fume("oak_spirit");
    public static final RegistryObject<Item> SPRUCE_HEART = fume("spruce_heart");
    public static final RegistryObject<Item> BIRCH_SOUL = fume("birch_soul");
    public static final RegistryObject<Item> CLOUDY_OIL = fume("cloudy_oil");
    public static final RegistryObject<Item> ACACIA_RESIN = fume("acacia_resin");
    public static final RegistryObject<Item> CLEANSING_BALM = fume("cleansing_balm");
    public static final RegistryObject<Item> FIERY_UNGUENT = fume("fiery_unguent");
    public static final RegistryObject<Item> DROPLET_OF_WISDOM = fume("droplet_of_wisdom");
    public static final RegistryObject<Item> STONE_ICHOR = fume("stone_ichor");
    public static final RegistryObject<Item> EBB_OF_DEATH = fume("ebb_of_death");
    public static final RegistryObject<Item> LIQUID_WITCHCRAFT = fume("liquid_witchcraft");
    public static final RegistryObject<Item> DEMONIC_ELIXIR = fume("demonic_elixir");
    public static final RegistryObject<Item> HEAVEN_EXTRACT = fume("heaven_extract");
    public static final RegistryObject<Item> SWIRL_OF_DEPTHS = fume("swirl_of_depths");
    public static final RegistryObject<Item> OIL_OF_VITRIOL = fume("oil_of_vitriol");
    public static final RegistryObject<Item> ESSENCE_OF_VITALITY = fume("essence_of_vitality");
    public static final RegistryObject<Item> OTHERWORLDLY_TEARS = fume("otherworldly_tears");
    public static final RegistryObject<Item> WOOD_ASH = material("wood_ash");
    public static final RegistryObject<Item> BONE_NEEDLE = material("bone_needle");
    public static final RegistryObject<Item> PENTACLE = material("pentacle");

    static {
        tools("silver", com.bewitchment.item.ModItemTier.SILVER);
        tools("cold_iron", com.bewitchment.item.ModItemTier.COLD_IRON);
        armor("silver", com.bewitchment.item.ModArmorMaterial.SILVER);
        armor("cold_iron", com.bewitchment.item.ModArmorMaterial.COLD_IRON);
    }

    private static void tools(String metal, com.bewitchment.item.ModItemTier tier) {
        ITEMS.register(
                metal + "_sword",
                () ->
                        new net.minecraft.world.item.SwordItem(
                                tier, 3, -2.4F, new Item.Properties()));
        ITEMS.register(
                metal + "_pickaxe",
                () ->
                        new net.minecraft.world.item.PickaxeItem(
                                tier, 1, -2.8F, new Item.Properties()));
        ITEMS.register(
                metal + "_axe",
                () ->
                        new net.minecraft.world.item.AxeItem(
                                tier, 5.0F, -3.1F, new Item.Properties()));
        ITEMS.register(
                metal + "_shovel",
                () ->
                        new net.minecraft.world.item.ShovelItem(
                                tier, 1.5F, -3.0F, new Item.Properties()));
        ITEMS.register(
                metal + "_hoe",
                () ->
                        new net.minecraft.world.item.HoeItem(
                                tier,
                                -tier.getLevel(),
                                tier.getLevel() - 3.0F,
                                new Item.Properties()));
    }

    private static void armor(String metal, com.bewitchment.item.ModArmorMaterial material) {
        ITEMS.register(
                metal + "_helmet",
                () ->
                        new net.minecraft.world.item.ArmorItem(
                                material,
                                net.minecraft.world.item.ArmorItem.Type.HELMET,
                                new Item.Properties()));
        ITEMS.register(
                metal + "_chestplate",
                () ->
                        new net.minecraft.world.item.ArmorItem(
                                material,
                                net.minecraft.world.item.ArmorItem.Type.CHESTPLATE,
                                new Item.Properties()));
        ITEMS.register(
                metal + "_leggings",
                () ->
                        new net.minecraft.world.item.ArmorItem(
                                material,
                                net.minecraft.world.item.ArmorItem.Type.LEGGINGS,
                                new Item.Properties()));
        ITEMS.register(
                metal + "_boots",
                () ->
                        new net.minecraft.world.item.ArmorItem(
                                material,
                                net.minecraft.world.item.ArmorItem.Type.BOOTS,
                                new Item.Properties()));
    }

    private static RegistryObject<Item> fume(String name) {
        return ITEMS.register(
                name,
                () -> new Item(new Item.Properties().craftRemainder(EMPTY_JAR.get())));
    }

    private static RegistryObject<Item> material(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private ModItems() {}
}
