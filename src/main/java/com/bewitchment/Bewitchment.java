package com.bewitchment;

import com.mojang.logging.LogUtils;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import org.slf4j.Logger;

/** Entry point for Bewitchment Legacy Reforged on Forge 1.18.2. */
@Mod(Bewitchment.MOD_ID)
public final class Bewitchment {
    public static final String MOD_ID = "bewitchment";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Bewitchment() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        com.bewitchment.registry.ModCreatures.init();
        com.bewitchment.registry.ModBrooms.init();
        com.bewitchment.registry.ModEnchantments.ENCHANTMENTS.register(bus);
        com.bewitchment.world.LegacyStructureGeneration.register(bus);
        net.minecraftforge.fml.ModLoadingContext.get()
                .registerConfig(
                        net.minecraftforge.fml.config.ModConfig.Type.COMMON,
                        com.bewitchment.config.RitualConfig.SPEC,
                        "bewitchment-rituals.toml");
        com.bewitchment.machine.CauldronTile.init();
        com.bewitchment.world.CreatureSpawning.register();
        com.bewitchment.registry.ModVillagers.register(bus);
        com.bewitchment.registry.ModEffects.EFFECTS.register(bus);
        bus.addListener(this::curioSlots);
        com.bewitchment.registry.ModSounds.SOUNDS.register(bus);
        com.bewitchment.machine.PlacedItemInteraction.register();
        com.bewitchment.loot.AthameLoot.register();
        net.minecraftforge.fml.ModLoadingContext.get()
                .registerConfig(
                        net.minecraftforge.fml.config.ModConfig.Type.COMMON,
                        com.bewitchment.config.ToolConfig.SPEC,
                        "bewitchment-tools.toml");
        net.minecraftforge.fml.ModLoadingContext.get()
                .registerConfig(
                        net.minecraftforge.fml.config.ModConfig.Type.COMMON,
                        com.bewitchment.world.WorldGenerationConfig.SPEC);
        com.bewitchment.world.ElderWorldGeneration.register(bus);
        com.bewitchment.world.ModOreGeneration.init();
        com.bewitchment.world.CoquinaGeneration.init();
        com.bewitchment.world.MossGeneration.init();
        com.bewitchment.world.CypressGeneration.init();
        com.bewitchment.world.DragonTree.init();
        com.bewitchment.world.JuniperGeneration.init();
        com.bewitchment.combat.MaterialEffects.register();
        com.bewitchment.machine.ModMachines.TILES.register(bus);
        com.bewitchment.machine.ModMachines.MENUS.register(bus);
        com.bewitchment.machine.ModMachines.RECIPES.register(bus);
        com.bewitchment.machine.ModMachines.TYPES.register(bus);
        com.bewitchment.registry.ModProjectiles.ENTITIES.register(bus);
        com.bewitchment.registry.ModClothing.init();
        com.bewitchment.registry.ModCoquina.init();
        com.bewitchment.registry.ModScornedBricks.init();
        com.bewitchment.registry.ModLegacyDecor.init();
        com.bewitchment.registry.ModSiphoningFlowers.init();
        com.bewitchment.registry.ModHerbs.init();
        com.bewitchment.registry.ModElder.init();
        com.bewitchment.registry.ModCypress.init();
        com.bewitchment.registry.ModDragonsBloodBuilding.init();
        com.bewitchment.registry.ModSigils.init();
        com.bewitchment.registry.ModAccessories.init();
        com.bewitchment.registry.ModStatues.init();
        com.bewitchment.registry.ModRituals.init();
        com.bewitchment.registry.ModDragonTree.init();
        com.bewitchment.registry.ModJuniper.init();
        com.bewitchment.registry.ModCandles.init();
        com.bewitchment.loot.HerbSeedLoot.SERIALIZERS.register(bus);
        com.bewitchment.registry.ModBlocks.BLOCKS.register(bus);
        com.bewitchment.registry.ModItems.ITEMS.register(bus);
        bus.addListener(this::setup);
    }

    private void curioSlots(net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent event) {
        for (var slot :
                new top.theillusivec4.curios.api.SlotTypePreset[] {
                    top.theillusivec4.curios.api.SlotTypePreset.HEAD,
                            top.theillusivec4.curios.api.SlotTypePreset.NECKLACE,
                    top.theillusivec4.curios.api.SlotTypePreset.HANDS,
                            top.theillusivec4.curios.api.SlotTypePreset.RING,
                    top.theillusivec4.curios.api.SlotTypePreset.BELT,
                            top.theillusivec4.curios.api.SlotTypePreset.CHARM,
                    top.theillusivec4.curios.api.SlotTypePreset.CURIO
                }) {
            net.minecraftforge.fml.InterModComms.sendTo(
                    top.theillusivec4.curios.api.CuriosApi.MODID,
                    top.theillusivec4.curios.api.SlotTypeMessage.REGISTER_TYPE,
                    () -> slot.getMessageBuilder().size(1).build());
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(com.bewitchment.world.WorldGenerationConfig::capture);
        event.enqueueWork(com.bewitchment.registry.ModProjectiles::setup);
        event.enqueueWork(com.bewitchment.world.CreatureSpawning::setup);
        event.enqueueWork(com.bewitchment.registry.ModElder::setup);
        event.enqueueWork(com.bewitchment.registry.ModCypress::setup);
        event.enqueueWork(com.bewitchment.registry.ModDragonTree::setup);
        event.enqueueWork(com.bewitchment.registry.ModJuniper::setup);
        LOGGER.info("Bewitchment Legacy Reforged 1.18.2 initialized");
    }
}
