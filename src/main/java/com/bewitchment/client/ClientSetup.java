package com.bewitchment.client;

import com.bewitchment.Bewitchment;
import com.bewitchment.block.GlyphBlock;
import com.bewitchment.registry.ModBlocks;
import com.bewitchment.registry.ModItems;
import com.bewitchment.registry.ModRituals;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(
        modid = Bewitchment.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT)
public final class ClientSetup {
    @SubscribeEvent
    public static void blockColors(RegisterColorHandlersEvent.Block event) {
        event.register(
                (state, world, pos, tint) -> switch (state.getValue(GlyphBlock.TYPE)) {
                    case 0 -> 0xe3dc3c;
                    case 2 -> 0xbb0000;
                    case 3 -> 0x770077;
                    default -> 0xffffff;
                },
                ModRituals.GLYPH.get());
        event.register((state, world, pos, tint) -> 0x3f76e4, ModBlocks.WITCHES_CAULDRON.get());
    }

    @SubscribeEvent
    public static void itemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tint) -> tint == 0 ? 0xe6c44f : 0xffffff, ModItems.SNAKE_VENOM.get());
        event.register((stack, tint) -> tint == 0 ? 0x9e0000 : 0xffffff, ModItems.BOTTLE_OF_BLOOD.get());
    }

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
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.SIGIL_TABLE_MENU.get(),
                            SigilTableScreen::new);
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.SPINNING_WHEEL_MENU.get(),
                            SpinningWheelScreen::new);
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModItems.TAGLOCK.get(),
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "bound"),
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.TaglockItem.bound(stack) ? 1 : 0);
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
                    net.minecraft.client.renderer.item.ItemProperties.register(
                            com.bewitchment.registry.ModItems.GRIMOIRE_MAGIA.get(),
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment", "alice"),
                            (stack, world, entity, seed) ->
                                    com.bewitchment.item.GrimoireMagiaItem.aliceVariant(stack)
                                            ? 1
                                            : 0);
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.DISTILLERY_MENU.get(),
                            DistilleryScreen::new);
                    net.minecraft.client.gui.screens.MenuScreens.register(
                            com.bewitchment.machine.ModMachines.OVEN_MENU.get(), OvenScreen::new);
                });
    }

    private ClientSetup() {}
}
