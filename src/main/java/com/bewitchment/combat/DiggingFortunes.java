package com.bewitchment.combat;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.machine.*;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bewitchment")
public final class DiggingFortunes {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void breakBlock(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (event.isCanceled()
                || !(event.getLevel() instanceof ServerLevel world)
                || player.level != world
                || !PlayerFortunes.eligible(player)
                || world.isOutsideBuildHeight(event.getPos())
                || !LoadedChunks.at(world, event.getPos())) return;
        FortuneDispatch.executeIf(
                player.getUUID(),
                new FortuneDispatch.Store() {
                    public FortuneData read() {
                        return PlayerFortunes.read(player);
                    }

                    public void write(FortuneData data) {
                        PlayerFortunes.write(player, data);
                    }
                },
                kind ->
                        DiggingFortuneRules.eligible(
                                kind,
                                event.getState().getBlock(),
                                world.dimension() == Level.NETHER),
                kind -> {
                    ResourceLocation table =
                            ResourceLocation.fromNamespaceAndPath(
                                    "bewitchment",
                                    "chests/"
                                            + (kind == FortuneData.Kind.TREASURE
                                                    ? "materials"
                                                    : "nether_materials"));
                    Vec3 origin = Vec3.atCenterOf(event.getPos());
                    LootContext context =
                            new LootContext.Builder(world)
                                    .withRandom(player.getRandom())
                                    .withLuck(player.getLuck())
                                    .withParameter(LootContextParams.ORIGIN, origin)
                                    .withParameter(LootContextParams.THIS_ENTITY, player)
                                    .create(LootContextParamSets.CHEST);
                    for (ItemStack stack :
                            world.getServer().getLootTables().get(table).getRandomItems(context)) {
                        if (stack.isEmpty()) continue;
                        ItemEntity item =
                                new ItemEntity(world, origin.x, origin.y, origin.z, stack);
                        item.setNoPickUpDelay();
                        world.addFreshEntity(item);
                    }
                });
    }

    private DiggingFortunes() {}
}
