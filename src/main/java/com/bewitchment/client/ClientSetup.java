package com.bewitchment.client;

import com.bewitchment.Bewitchment;
import com.bewitchment.registry.ModBlocks;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(
        modid = Bewitchment.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT)
public final class ClientSetup {
    @SubscribeEvent
    public static void renderers(
            net.minecraftforge.client.event.EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                com.bewitchment.machine.ModMachines.GLYPH.get(), GlyphRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.IMP.get(), ImpRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.WEREWOLF.get(), WerewolfRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.CAMBION.get(), CambionRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.LEONARD.get(), LeonardRenderer::new);
        for (var broom : com.bewitchment.registry.ModBrooms.ENTITIES.values())
            event.registerEntityRenderer(broom.get(), BroomRenderer::new);
        event.registerBlockEntityRenderer(
                com.bewitchment.machine.ModMachines.POPPET_SHELF.get(), PoppetShelfRenderer::new);
        event.registerBlockEntityRenderer(
                com.bewitchment.machine.ModMachines.STATUE.get(), StatueRenderer::new);
        event.registerBlockEntityRenderer(
                com.bewitchment.machine.ModMachines.PLACED_ITEM.get(), PlacedItemRenderer::new);
        event.registerBlockEntityRenderer(
                com.bewitchment.machine.ModMachines.JUNIPER_CHEST.get(), JuniperChestRenderer::new);
        event.registerBlockEntityRenderer(
                com.bewitchment.machine.ModMachines.DRAGONS_BLOOD_CHEST.get(),
                DragonsBloodChestRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModProjectiles.METAL_ARROW.get(), MetalArrowRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.FEUERWURM.get(), FeuerwurmRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.BAFOMETYR.get(), BafometyrRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.BAPHOMET.get(), BaphometRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.SNAKE.get(), SnakeRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.LIZARD.get(), LizardRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.TOAD.get(), ToadRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.RAVEN.get(), RavenRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.OWL.get(), OwlRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.DRUDEN.get(), DrudenRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.GHOST.get(), GhostRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.SHADOW_PERSON.get(),
                ShadowPersonRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.BLACK_DOG.get(), BlackDogRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.HELLHOUND.get(), HellhoundRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.CLEAVER.get(), CleaverRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.DEMON.get(), DemonRenderer::new);
        event.registerEntityRenderer(
                com.bewitchment.registry.ModCreatures.DEMONESS.get(), DemonessRenderer::new);
    }

    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(
                () -> {
                    top.theillusivec4.curios.api.client.CuriosRendererRegistry.register(
                            com.bewitchment.registry.ModAccessories.ITEMS
                                    .get(com.bewitchment.item.LegacyAccessoryItem.Kind.GIRDLE)
                                    .get(),
                            DryadGirdleRenderer::new);
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.HELLFIRE.get(), RenderType.cutout());
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModClothing.ITEMS.get("witches_hat").get(),
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "faith"),
                            (stack, world, entity, seed) ->
                                    ((com.bewitchment.item.WitchClothingItem) stack.getItem())
                                                    .faithVariant(stack)
                                            ? 1
                                            : 0);
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModItems.CONTRACT.get(),
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "bound"),
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.KillContractItem.signed(stack) ? 1 : 0);
                    net.minecraft.client.Minecraft.getInstance()
                            .getBlockColors()
                            .register(
                                    (state, world, pos, tint) -> {
                                        int type =
                                                state.getValue(
                                                        com.bewitchment.block.GlyphBlock.TYPE);
                                        return type == 2
                                                ? 0xbb0000
                                                : type == 3
                                                        ? 0x770077
                                                        : type == 0 ? 0xe3dc3c : 0xffffff;
                                    },
                                    com.bewitchment.registry.ModRituals.GLYPH.get());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModRituals.GLYPH.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(ModBlocks.SIGIL.get(), RenderType.cutout());
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.SIGIL_TABLE_MENU.get(),
                            SigilTableScreen::new);
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SIGIL_TABLE.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModDragonsBloodBuilding.DOOR.get(),
                            RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModDragonsBloodBuilding.TRAPDOOR.get(),
                            RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.FROSTFIRE.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModDragonTree.SAPLING.get(),
                            RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModDragonTree.POTTED.get(),
                            RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModDragonTree.LEAVES.get(),
                            RenderType.cutoutMipped());
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.SPINNING_WHEEL_MENU.get(),
                            SpinningWheelScreen::new);
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SPINNING_WHEEL.get(), RenderType.cutout());
                    for (var flower : com.bewitchment.registry.ModSiphoningFlowers.FLOWERS.values())
                        ItemBlockRenderTypes.setRenderLayer(flower.get(), RenderType.cutout());
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModItems.TAGLOCK.get(),
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "bound"),
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.TaglockItem.bound(stack) ? 1 : 0);
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SPANISH_MOSS.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SPANISH_MOSS_END.get(), RenderType.cutout());
                    for (String plant :
                            java.util.List.of(
                                    "blue_ink_cap", "frostflower", "torchwood", "embergrass"))
                        ItemBlockRenderTypes.setRenderLayer(
                                com.bewitchment.registry.ModLegacyDecor.BLOCKS.get(plant).get(),
                                RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModLegacyDecor.BLOCKS
                                    .get("dragons_blood_resin_block")
                                    .get(),
                            RenderType.translucent());
                    for (String ice :
                            java.util.List.of(
                                    "perpetual_ice",
                                    "perpetual_ice_stairs",
                                    "perpetual_ice_slab",
                                    "perpetual_ice_fence"))
                        ItemBlockRenderTypes.setRenderLayer(
                                com.bewitchment.registry.ModLegacyDecor.BLOCKS.get(ice).get(),
                                RenderType.translucent());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.BRAZIER.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.CRYSTAL_BALL.get(), RenderType.translucent());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.WITCHES_CAULDRON.get(), RenderType.translucent());
                    net.minecraft.client.Minecraft.getInstance()
                            .getBlockColors()
                            .register(
                                    (state, world, pos, tint) -> 0x3F76E4,
                                    ModBlocks.WITCHES_CAULDRON.get());
                    var variant =
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "legacy_variant");
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModItems.EYE_OF_OLD.get(),
                            variant,
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.LegacyItemVariants.eye(
                                            stack.getHoverName().getString()));
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            net.minecraftforge.registries.ForgeRegistries.ITEMS.getValue(
                                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                            "bewitchment", "cold_iron_sword")),
                            variant,
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.LegacyItemVariants.sword(
                                            stack.getHoverName().getString()));
                    var itemColors = net.minecraft.client.Minecraft.getInstance().getItemColors();
                    itemColors.register(
                            (stack, tint) -> tint == 0 ? 0xe6c44f : 0xffffff,
                            com.bewitchment.registry.ModItems.SNAKE_VENOM.get());
                    itemColors.register(
                            (stack, tint) -> tint == 0 ? 0x9e0000 : 0xffffff,
                            com.bewitchment.registry.ModItems.BOTTLE_OF_BLOOD.get());
                    com.bewitchment.registry.ModCandles.BLOCKS
                            .values()
                            .forEach(
                                    candle ->
                                            ItemBlockRenderTypes.setRenderLayer(
                                                    candle.get(), RenderType.cutout()));
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModItems.GRIMOIRE_MAGIA.get(),
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "alice"),
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.GrimoireMagiaItem.aliceVariant(stack)
                                            ? 1
                                            : 0);
                    for (var block :
                            java.util.List.of(
                                    com.bewitchment.registry.ModJuniper.SAPLING,
                                    com.bewitchment.registry.ModJuniper.POTTED,
                                    com.bewitchment.registry.ModJuniper.DOOR,
                                    com.bewitchment.registry.ModJuniper.TRAPDOOR))
                        ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModJuniper.LEAVES.get(),
                            RenderType.cutoutMipped());
                    for (var block :
                            java.util.List.of(
                                    com.bewitchment.registry.ModCypress.SAPLING,
                                    com.bewitchment.registry.ModCypress.POTTED,
                                    com.bewitchment.registry.ModCypress.DOOR,
                                    com.bewitchment.registry.ModCypress.TRAPDOOR))
                        ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModCypress.LEAVES.get(),
                            RenderType.cutoutMipped());
                    for (var block :
                            java.util.List.of(
                                    com.bewitchment.registry.ModElder.SAPLING,
                                    com.bewitchment.registry.ModElder.POTTED,
                                    com.bewitchment.registry.ModElder.DOOR,
                                    com.bewitchment.registry.ModElder.TRAPDOOR))
                        ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            com.bewitchment.registry.ModElder.LEAVES.get(),
                            RenderType.cutoutMipped());
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.DISTILLERY_MENU.get(),
                            DistilleryScreen::new);
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.DISTILLERY.get(), RenderType.translucent());
                    for (var altar : com.bewitchment.registry.ModLegacyDecor.altarBlocks())
                        ItemBlockRenderTypes.setRenderLayer(altar, RenderType.cutout());
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.OVEN_MENU.get(), OvenScreen::new);
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.WITCHES_OVEN.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.CROP_GARLIC.get(), RenderType.cutout());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.CROP_WHITE_SAGE.get(), RenderType.cutout());
                    com.bewitchment.registry.ModHerbs.CROPS
                            .values()
                            .forEach(
                                    crop ->
                                            ItemBlockRenderTypes.setRenderLayer(
                                                    crop.get(), RenderType.cutout()));
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SALT_ORE.get(), RenderType.cutoutMipped());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SALT_BARRIER.get(), RenderType.cutout());
                    // Legacy models overlay transparent mineral textures on stone.
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.SILVER_ORE.get(), RenderType.cutoutMipped());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.AMETHYST_ORE.get(), RenderType.cutoutMipped());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.GARNET_ORE.get(), RenderType.cutoutMipped());
                    ItemBlockRenderTypes.setRenderLayer(
                            ModBlocks.OPAL_ORE.get(), RenderType.cutoutMipped());
                });
    }

    private ClientSetup() {}
}
