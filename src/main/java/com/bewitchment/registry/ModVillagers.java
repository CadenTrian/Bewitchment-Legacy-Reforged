package com.bewitchment.registry;

import com.bewitchment.trade.VillageTrades;
import com.google.common.collect.ImmutableSet;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.*;

public final class ModVillagers {
    public static final DeferredRegister<PoiType> POIS =
            DeferredRegister.create(ForgeRegistries.POI_TYPES, "bewitchment");
    public static final DeferredRegister<VillagerProfession> PROFESSIONS =
            DeferredRegister.create(ForgeRegistries.PROFESSIONS, "bewitchment");
    public static final RegistryObject<PoiType> HEDGE_POI =
            POIS.register(
                    "hedge_witch",
                    () ->
                            new PoiType(
                                    "bewitchment:hedge_witch",
                                    ImmutableSet.copyOf(
                                            ModBlocks.BRAZIER
                                                    .get()
                                                    .getStateDefinition()
                                                    .getPossibleStates()),
                                    1,
                                    1));
    public static final RegistryObject<VillagerProfession> HEDGE_WITCH =
            PROFESSIONS.register(
                    "hedge_witch",
                    () ->
                            new VillagerProfession(
                                    "bewitchment:hedge_witch",
                                    HEDGE_POI.get(),
                                    ImmutableSet.of(),
                                    ImmutableSet.of(),
                                    SoundEvents.VILLAGER_WORK_CLERIC));
    public static final RegistryObject<PoiType> ALCHEMY_POI =
            POIS.register(
                    "alchemist",
                    () ->
                            new PoiType(
                                    "bewitchment:alchemist",
                                    ImmutableSet.copyOf(
                                            ModBlocks.DISTILLERY
                                                    .get()
                                                    .getStateDefinition()
                                                    .getPossibleStates()),
                                    1,
                                    1));
    public static final RegistryObject<VillagerProfession> ALCHEMIST =
            PROFESSIONS.register(
                    "alchemist",
                    () ->
                            new VillagerProfession(
                                    "bewitchment:alchemist",
                                    ALCHEMY_POI.get(),
                                    ImmutableSet.of(),
                                    ImmutableSet.of(),
                                    SoundEvents.VILLAGER_WORK_CLERIC));

    public static void register(IEventBus bus) {
        POIS.register(bus);
        PROFESSIONS.register(bus);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(ModVillagers::trades);
    }

    private static void trades(VillagerTradesEvent event) {
        boolean witch = event.getType() == HEDGE_WITCH.get();
        if (!witch && event.getType() != ALCHEMIST.get()) return;
        for (int level = 1; level <= 5; level++) {
            final int tier = level;
            for (VillageTrades.Entry entry : VillageTrades.entries(witch, level))
                event.getTrades()
                        .get(level)
                        .add((entity, random) -> VillageTrades.offer(entry, tier, random));
        }
    }

    private ModVillagers() {}
}
