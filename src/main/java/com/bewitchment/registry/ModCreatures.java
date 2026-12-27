package com.bewitchment.registry;

import com.bewitchment.entity.*;

import net.minecraft.world.entity.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.*;

@net.minecraftforge.fml.common.Mod.EventBusSubscriber(
        modid = "bewitchment",
        bus = net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus.MOD)
public final class ModCreatures {
    public static final RegistryObject<EntityType<FeuerwurmEntity>> FEUERWURM =
            ModProjectiles.ENTITIES.register(
                    "feuerwurm",
                    () ->
                            EntityType.Builder.of(FeuerwurmEntity::new, MobCategory.MONSTER)
                                    .sized(1.45F, .85F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:feuerwurm"));

    @net.minecraftforge.eventbus.api.SubscribeEvent
    public static void attributes(
            net.minecraftforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(IMP.get(), ImpEntity.attributes().build());
        event.put(LEONARD.get(), LeonardEntity.attributes().build());
        event.put(CAMBION.get(), CambionEntity.attributes().build());
        event.put(WEREWOLF.get(), WerewolfEntity.attributes().build());
        event.put(BLACK_DOG.get(), BlackDogEntity.attributes().build());
        event.put(SNAKE.get(), SnakeEntity.attributes().build());
        event.put(LIZARD.get(), LizardEntity.attributes().build());
        event.put(TOAD.get(), ToadEntity.attributes().build());
        event.put(RAVEN.get(), LegacyBirdEntity.attributes(false).build());
        event.put(OWL.get(), LegacyBirdEntity.attributes(true).build());
        event.put(DRUDEN.get(), DrudenEntity.attributes().build());
        event.put(GHOST.get(), GhostEntity.attributes().build());
        event.put(SHADOW_PERSON.get(), ShadowPersonEntity.attributes().build());
        event.put(HELLHOUND.get(), HellhoundEntity.attributes().build());
        event.put(CLEAVER.get(), CleaverEntity.attributes().build());
        event.put(BAPHOMET.get(), BaphometEntity.attributes().build());
        event.put(DEMONESS.get(), DemonEntity.attributes().build());
        event.put(DEMON.get(), DemonEntity.attributes().build());
        event.put(FEUERWURM.get(), FeuerwurmEntity.attributes().build());
        event.put(BAFOMETYR.get(), BafometyrEntity.attributes().build());
    }

    public static final RegistryObject<Item> FEUERWURM_EGG =
            ModItems.ITEMS.register(
                    "feuerwurm_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    FEUERWURM,
                                    0x7c0902,
                                    0x568203,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<BafometyrEntity>> BAFOMETYR =
            ModProjectiles.ENTITIES.register(
                    "bafometyr",
                    () ->
                            EntityType.Builder.of(BafometyrEntity::new, MobCategory.MONSTER)
                                    .sized(.8F, 2F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:bafometyr"));
    public static final RegistryObject<net.minecraft.sounds.SoundEvent> BAFOMETYR_HURT =
            ModSounds.SOUNDS.register(
                    "bafometyr_hurt",
                    () ->
                            new net.minecraft.sounds.SoundEvent(
                                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                            "bewitchment", "bafometyr_hurt")));
    public static final RegistryObject<net.minecraft.sounds.SoundEvent> BAFOMETYR_DEATH =
            ModSounds.SOUNDS.register(
                    "bafometyr_death",
                    () ->
                            new net.minecraft.sounds.SoundEvent(
                                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                            "bewitchment", "bafometyr_death")));
    public static final RegistryObject<Item> BAFOMETYR_EGG =
            ModItems.ITEMS.register(
                    "bafometyr_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    BAFOMETYR,
                                    0xf5f5dc,
                                    0x9f8170,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<BaphometEntity>> BAPHOMET =
            ModProjectiles.ENTITIES.register(
                    "baphomet",
                    () ->
                            EntityType.Builder.of(BaphometEntity::new, MobCategory.MONSTER)
                                    .sized(1, 3.6F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:baphomet"));
    public static final RegistryObject<EntityType<DemonEntity>> DEMON =
            ModProjectiles.ENTITIES.register(
                    "demon",
                    () ->
                            EntityType.Builder.of(DemonEntity::new, MobCategory.MONSTER)
                                    .sized(1.425F, 3.8F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:demon"));
    public static final RegistryObject<EntityType<DemonessEntity>> DEMONESS =
            ModProjectiles.ENTITIES.register(
                    "demoness",
                    () ->
                            EntityType.Builder.of(DemonessEntity::new, MobCategory.MONSTER)
                                    .sized(1.425F, 3.8F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:demoness"));
    public static final RegistryObject<Item> DEMON_EGG =
            ModItems.ITEMS.register(
                    "demon_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    DEMON,
                                    0x555555,
                                    0xed2939,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> DEMONESS_EGG =
            ModItems.ITEMS.register(
                    "demoness_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    DEMONESS,
                                    0x555555,
                                    0xed2939,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<CleaverEntity>> CLEAVER =
            ModProjectiles.ENTITIES.register(
                    "cleaver",
                    () ->
                            EntityType.Builder.of(CleaverEntity::new, MobCategory.MONSTER)
                                    .sized(1, 2.5F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:cleaver"));
    public static final RegistryObject<Item> CLEAVER_EGG =
            ModItems.ITEMS.register(
                    "cleaver_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    CLEAVER,
                                    0x5c4033,
                                    0x483c32,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<net.minecraft.sounds.SoundEvent>
            CLEAVER_IDLE = ModSounds.CLEAVER_LIVING,
            CLEAVER_HURT = cleaverSound("cleaver_hurt"),
            CLEAVER_DEATH = cleaverSound("cleaver_death");

    private static RegistryObject<net.minecraft.sounds.SoundEvent> cleaverSound(String name) {
        return ModSounds.SOUNDS.register(
                name,
                () ->
                        new net.minecraft.sounds.SoundEvent(
                                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                        "bewitchment", name)));
    }

    public static final RegistryObject<EntityType<HellhoundEntity>> HELLHOUND =
            ModProjectiles.ENTITIES.register(
                    "hellhound",
                    () ->
                            EntityType.Builder.of(HellhoundEntity::new, MobCategory.MONSTER)
                                    .sized(1, 1.25F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:hellhound"));
    public static final RegistryObject<Item> HELLHOUND_EGG =
            ModItems.ITEMS.register(
                    "hellhound_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    HELLHOUND,
                                    0x555555,
                                    0xed2939,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<ShadowPersonEntity>> SHADOW_PERSON =
            ModProjectiles.ENTITIES.register(
                    "shadow_person",
                    () ->
                            EntityType.Builder.of(ShadowPersonEntity::new, MobCategory.MONSTER)
                                    .sized(1, 2.25F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:shadow_person"));
    public static final RegistryObject<Item> SHADOW_PERSON_EGG =
            ModItems.ITEMS.register(
                    "shadow_person_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    SHADOW_PERSON, 0, 0, new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<GhostEntity>> GHOST =
            ModProjectiles.ENTITIES.register(
                    "ghost",
                    () ->
                            EntityType.Builder.of(GhostEntity::new, MobCategory.MONSTER)
                                    .sized(.6F, 1.8F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:ghost"));
    public static final RegistryObject<Item> GHOST_EGG =
            ModItems.ITEMS.register(
                    "ghost_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    GHOST, 0, 0x8f9779, new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<DrudenEntity>> DRUDEN =
            ModProjectiles.ENTITIES.register(
                    "druden",
                    () ->
                            EntityType.Builder.of(DrudenEntity::new, MobCategory.MONSTER)
                                    .sized(1.425F, 3.7F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:druden"));
    public static final RegistryObject<Item> DRUDEN_EGG =
            ModItems.ITEMS.register(
                    "druden_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    DRUDEN,
                                    0x228b22,
                                    0x8a3324,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<RavenEntity>> RAVEN =
            ModProjectiles.ENTITIES.register(
                    "raven",
                    () ->
                            EntityType.Builder.of(RavenEntity::new, MobCategory.CREATURE)
                                    .sized(.4F, .4F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:raven"));
    public static final RegistryObject<EntityType<OwlEntity>> OWL =
            ModProjectiles.ENTITIES.register(
                    "owl",
                    () ->
                            EntityType.Builder.of(OwlEntity::new, MobCategory.CREATURE)
                                    .sized(.4F, .9F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:owl"));
    public static final RegistryObject<Item> RAVEN_EGG =
            ModItems.ITEMS.register(
                    "raven_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    RAVEN,
                                    0x222222,
                                    0x280638,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> OWL_EGG =
            ModItems.ITEMS.register(
                    "owl_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    OWL,
                                    0xaf813f,
                                    0x6e5127,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<net.minecraft.sounds.SoundEvent>
            RAVEN_CRY = cleaverSound("raven_cry"),
            OWL_HOOT = cleaverSound("owl_hoot");
    public static final RegistryObject<EntityType<LizardEntity>> LIZARD =
            ModProjectiles.ENTITIES.register(
                    "lizard",
                    () ->
                            EntityType.Builder.of(LizardEntity::new, MobCategory.CREATURE)
                                    .sized(.3F, .3F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:lizard"));
    public static final RegistryObject<EntityType<ToadEntity>> TOAD =
            ModProjectiles.ENTITIES.register(
                    "toad",
                    () ->
                            EntityType.Builder.of(ToadEntity::new, MobCategory.CREATURE)
                                    .sized(1, .3F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:toad"));
    public static final RegistryObject<Item> LIZARD_EGG =
            ModItems.ITEMS.register(
                    "lizard_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    LIZARD,
                                    0x568203,
                                    0x0070bb,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> TOAD_EGG =
            ModItems.ITEMS.register(
                    "toad_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    TOAD,
                                    0xa9ba9d,
                                    0xc3b091,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<net.minecraft.sounds.SoundEvent>
            TOAD_IDLE = cleaverSound("toad_idle"),
            TOAD_HURT = cleaverSound("toad_hurt"),
            TOAD_DEATH = cleaverSound("toad_death");
    public static final RegistryObject<EntityType<SnakeEntity>> SNAKE =
            ModProjectiles.ENTITIES.register(
                    "snake",
                    () ->
                            EntityType.Builder.of(SnakeEntity::new, MobCategory.CREATURE)
                                    .sized(1, .3F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:snake"));
    public static final RegistryObject<Item> SNAKE_EGG =
            ModItems.ITEMS.register(
                    "snake_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    SNAKE,
                                    0xff9779,
                                    0x696969,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<BlackDogEntity>> BLACK_DOG =
            ModProjectiles.ENTITIES.register(
                    "black_dog",
                    () ->
                            EntityType.Builder.of(BlackDogEntity::new, MobCategory.MONSTER)
                                    .sized(1.08F, 1.53F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:black_dog"));
    public static final RegistryObject<Item> BLACK_DOG_EGG =
            ModItems.ITEMS.register(
                    "black_dog_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    BLACK_DOG, 0, 0, new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> BAPHOMET_EGG =
            ModItems.ITEMS.register(
                    "baphomet_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    BAPHOMET,
                                    0x472f22,
                                    0x690303,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<EntityType<LeonardEntity>> LEONARD =
            ModProjectiles.ENTITIES.register(
                    "leonard",
                    () ->
                            EntityType.Builder.of(LeonardEntity::new, MobCategory.MONSTER)
                                    .sized(1.0F, 3.8F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:leonard"));
    public static final RegistryObject<EntityType<ImpEntity>> IMP =
            ModProjectiles.ENTITIES.register(
                    "imp",
                    () ->
                            EntityType.Builder.of(ImpEntity::new, MobCategory.MONSTER)
                                    .sized(.8F, 1.6F)
                                    .fireImmune()
                                    .clientTrackingRange(8)
                                    .build("bewitchment:imp"));
    public static final RegistryObject<EntityType<WerewolfEntity>> WEREWOLF =
            ModProjectiles.ENTITIES.register(
                    "werewolf",
                    () ->
                            EntityType.Builder.of(WerewolfEntity::new, MobCategory.MONSTER)
                                    .sized(1.2F, 3.2F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:werewolf"));
    public static final RegistryObject<EntityType<CambionEntity>> CAMBION =
            ModProjectiles.ENTITIES.register(
                    "cambion",
                    () ->
                            EntityType.Builder.of(CambionEntity::new, MobCategory.MONSTER)
                                    .sized(.8F, 2F)
                                    .clientTrackingRange(8)
                                    .build("bewitchment:cambion"));
    public static final RegistryObject<Item> LEONARD_EGG =
            ModItems.ITEMS.register(
                    "leonard_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    LEONARD,
                                    0x472f22,
                                    0xe8c91a,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> IMP_EGG =
            ModItems.ITEMS.register(
                    "imp_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    IMP,
                                    0x660000,
                                    0x555d50,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> WEREWOLF_EGG =
            ModItems.ITEMS.register(
                    "werewolf_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    WEREWOLF,
                                    0x9f8170,
                                    0x954535,
                                    new Item.Properties().tab(ModItems.TAB)));
    public static final RegistryObject<Item> CAMBION_EGG =
            ModItems.ITEMS.register(
                    "cambion_spawn_egg",
                    () ->
                            new ForgeSpawnEggItem(
                                    CAMBION,
                                    0xc41e3a,
                                    0x483c32,
                                    new Item.Properties().tab(ModItems.TAB)));

    public static void init() {}

    private ModCreatures() {}
}
