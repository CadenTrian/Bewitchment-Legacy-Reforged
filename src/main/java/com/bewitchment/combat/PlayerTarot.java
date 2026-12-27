package com.bewitchment.combat;

import com.bewitchment.machine.TarotCompanions;
import com.bewitchment.machine.TarotHistory;
import com.bewitchment.machine.TarotProtection;
import com.bewitchment.machine.TarotReading;
import com.bewitchment.registry.ModClothing;
import com.bewitchment.registry.ModCreatures;
import com.bewitchment.world.DemonPledges;

import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.UUID;
import java.util.function.IntPredicate;

public final class PlayerTarot {
    public static void read(Player reader, boolean allowed, IntPredicate pay) {
        if (reader.level.isClientSide) return;
        UUID id = TarotReading.boundId(reader.getMainHandItem().getTag());
        ServerPlayer target = id == null ? null : reader.getServer().getPlayerList().getPlayer(id);
        int[] count = {0};
        String outcome =
                TarotReading.read(
                        reader.getUUID(),
                        new TarotReading.Access() {
                            public boolean eligible() {
                                return allowed && PlayerFortunes.eligible(reader);
                            }

                            public UUID target() {
                                return id;
                            }

                            public boolean online() {
                                return target != null;
                            }

                            public boolean pay(int amount) {
                                return pay.test(amount);
                            }

                            public boolean shrouded() {
                                EquipmentSlot[] slots = {
                                    EquipmentSlot.HEAD,
                                    EquipmentSlot.CHEST,
                                    EquipmentSlot.LEGS,
                                    EquipmentSlot.FEET
                                };
                                String[] armor = new String[4];
                                for (int i = 0; i < slots.length; i++) {
                                    ItemStack stack = target.getItemBySlot(slots[i]);
                                    ResourceLocation key = stack.getItem().getRegistryName();
                                    armor[i] =
                                            stack.isEmpty() || key == null ? null : key.toString();
                                }
                                return TarotReading.shrouded(armor);
                            }

                            public String reveal() {
                                TarotHistory.Category category =
                                        TarotHistory.choose(
                                                target.getRandom()
                                                        .nextInt(
                                                                TarotHistory.Category.values()
                                                                        .length));
                                switch (category) {
                                    case COMPANIONS:
                                        return companions(target);
                                    case PROTECTION:
                                        if (TarotProtection.heldTotem(
                                                target.getMainHandItem(), target.getOffhandItem()))
                                            return "carried_protection";
                                        for (int slot = 0;
                                                slot < target.getInventory().getContainerSize();
                                                slot++)
                                            if (TarotProtection.poppet(
                                                    target.getInventory().getItem(slot),
                                                    target.getUUID())) return "carried_protection";
                                        return "no_carried_protection";
                                    case MONSTER_KILLS:
                                        count[0] =
                                                TarotHistory.monsterKills(
                                                        ForgeRegistries.ENTITIES.getValues(),
                                                        type ->
                                                                target.getStats()
                                                                        .getValue(
                                                                                Stats.ENTITY_KILLED
                                                                                        .get(
                                                                                                type)));
                                        return "monster_kills";
                                    case PEOPLE_KILLS:
                                        count[0] =
                                                TarotHistory.peopleKills(
                                                        target.getStats()
                                                                .getValue(
                                                                        Stats.CUSTOM.get(
                                                                                Stats
                                                                                        .PLAYER_KILLS)),
                                                        target.getStats()
                                                                .getValue(
                                                                        Stats.ENTITY_KILLED.get(
                                                                                EntityType
                                                                                        .VILLAGER)));
                                        return "people_kills";
                                    case BOSSES:
                                        return TarotHistory.defeatedBoss(
                                                        target.getStats()
                                                                .getValue(
                                                                        Stats.ENTITY_KILLED.get(
                                                                                EntityType.WITHER)),
                                                        target.getStats()
                                                                .getValue(
                                                                        Stats.ENTITY_KILLED.get(
                                                                                EntityType
                                                                                        .ENDER_DRAGON)),
                                                        target.getStats()
                                                                .getValue(
                                                                        Stats.ENTITY_KILLED.get(
                                                                                ModCreatures.LEONARD
                                                                                        .get())),
                                                        target.getStats()
                                                                .getValue(
                                                                        Stats.ENTITY_KILLED.get(
                                                                                ModCreatures
                                                                                        .BAPHOMET
                                                                                        .get())))
                                                ? "has_boss"
                                                : "no_boss";
                                    case PLEDGES:
                                        return TarotHistory.pledged(
                                                        DemonPledges.get(target.getLevel()),
                                                        target.getUUID())
                                                ? "pledged"
                                                : "not_pledged";
                                    case NOTHING:
                                        return "nothing";
                                    case FORTUNE:
                                        return TarotReading.reveal(
                                                1,
                                                PlayerFortunes.read(target).kind(),
                                                false,
                                                false,
                                                "");
                                    case EFFECTS:
                                        return TarotReading.reveal(
                                                2,
                                                null,
                                                target.getActiveEffects().stream()
                                                        .anyMatch(effect -> !effect.isAmbient()),
                                                false,
                                                "");
                                    case CURSES:
                                        return TarotReading.reveal(
                                                3,
                                                null,
                                                false,
                                                !PlayerCurses.read(target).active().isEmpty(),
                                                "");
                                    case ATTIRE:
                                        String attire = "";
                                        for (String family :
                                                new String[] {
                                                    "green_witch",
                                                    "besmirched",
                                                    "alchemist",
                                                    "witches"
                                                })
                                            if (ModClothing.hasSet(target, family)) {
                                                attire = family;
                                                break;
                                            }
                                        return TarotReading.reveal(4, null, false, false, attire);
                                }
                                throw new IllegalStateException(
                                        "Unsupported tarot category: " + category);
                            }
                        });
        // Resolve display names from the online player, never from untrusted boundName NBT.
        reader.displayClientMessage(
                new TranslatableComponent(
                        "tarot.bewitchment." + outcome,
                        target == null ? new TextComponent("") : target.getDisplayName(),
                        count[0]),
                true);
    }

    private static String companions(ServerPlayer target) {
        java.util.List<Iterable<net.minecraft.world.entity.Entity>> worlds =
                new java.util.ArrayList<>();
        for (net.minecraft.server.level.ServerLevel world : target.getServer().getAllLevels())
            worlds.add(world.getAllEntities());
        TarotCompanions.Result result =
                TarotCompanions.scan(
                        worlds,
                        entity -> {
                            if (entity instanceof net.minecraft.world.entity.TamableAnimal) {
                                net.minecraft.world.entity.TamableAnimal pet =
                                        (net.minecraft.world.entity.TamableAnimal) entity;
                                return TarotCompanions.owned(
                                        pet.isAlive(),
                                        pet.isTame(),
                                        pet.getOwnerUUID(),
                                        target.getUUID());
                            }
                            if (entity
                                    instanceof
                                    net.minecraft.world.entity.animal.horse.AbstractHorse) {
                                net.minecraft.world.entity.animal.horse.AbstractHorse horse =
                                        (net.minecraft.world.entity.animal.horse.AbstractHorse)
                                                entity;
                                return TarotCompanions.owned(
                                        horse.isAlive(),
                                        horse.isTamed(),
                                        horse.getOwnerUUID(),
                                        target.getUUID());
                            }
                            return false;
                        },
                        TarotCompanions.LIMIT);
        return result == TarotCompanions.Result.FOUND
                ? "companion_found"
                : result == TarotCompanions.Result.NONE
                        ? "no_loaded_companion"
                        : "companion_incomplete";
    }

    private PlayerTarot() {}
}
