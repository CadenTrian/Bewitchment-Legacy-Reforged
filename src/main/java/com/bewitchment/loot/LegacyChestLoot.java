package com.bewitchment.loot;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

/** MiscHandler's two additive chest pools, using the original nested loot tables. */
@Mod.EventBusSubscriber(modid = "bewitchment")
public final class LegacyChestLoot {
    public static final ResourceLocation MATERIALS =
            ResourceLocation.fromNamespaceAndPath("bewitchment", "chests/materials");
    public static final ResourceLocation NETHER_MATERIALS =
            ResourceLocation.fromNamespaceAndPath("bewitchment", "chests/nether_materials");
    public static final String MATERIALS_POOL = "bewitchment_materials_pool";
    public static final String NETHER_POOL = "bewitchment_nether_materials_pool";
    public static final Set<ResourceLocation> CHESTS =
            Collections.unmodifiableSet(
                    new LinkedHashSet<>(
                            Arrays.asList(
                                    BuiltInLootTables.SIMPLE_DUNGEON,
                                    BuiltInLootTables.ABANDONED_MINESHAFT,
                                    BuiltInLootTables.STRONGHOLD_CORRIDOR,
                                    BuiltInLootTables.STRONGHOLD_CROSSING,
                                    BuiltInLootTables.STRONGHOLD_LIBRARY,
                                    BuiltInLootTables.NETHER_BRIDGE,
                                    // The pre-1.14 blacksmith chest became the weaponsmith chest;
                                    // do not broaden to every village chest.
                                    BuiltInLootTables.VILLAGE_WEAPONSMITH,
                                    BuiltInLootTables.JUNGLE_TEMPLE,
                                    BuiltInLootTables.DESERT_PYRAMID,
                                    BuiltInLootTables.IGLOO_CHEST,
                                    BuiltInLootTables.END_CITY_TREASURE,
                                    BuiltInLootTables.WOODLAND_MANSION)));

    @SubscribeEvent
    public static void load(LootTableLoadEvent event) {
        if (!CHESTS.contains(event.getName())) return;
        LootTable table = event.getTable();
        // Legacy inserts the Nether pool first. Never replace existing vanilla or other-mod pools.
        if (BuiltInLootTables.NETHER_BRIDGE.equals(event.getName()))
            add(table, NETHER_POOL, NETHER_MATERIALS);
        add(table, MATERIALS_POOL, MATERIALS);
    }

    private static void add(LootTable table, String poolName, ResourceLocation reference) {
        // A repeated load notification must not duplicate rewards; respect an existing named pool.
        if (table.getPool(poolName) != null) return;
        table.addPool(
                LootPool.lootPool()
                        .name(poolName)
                        .setRolls(ConstantValue.exactly(1))
                        .setBonusRolls(UniformGenerator.between(0, 1))
                        .add(
                                LootTableReference.lootTableReference(reference)
                                        .setWeight(5)
                                        .setQuality(0))
                        .build());
    }

    private LegacyChestLoot() {}
}
