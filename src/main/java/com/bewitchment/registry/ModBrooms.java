package com.bewitchment.registry;

import com.bewitchment.entity.*;
import com.bewitchment.item.BroomItem;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

import java.util.*;

public final class ModBrooms {
    public static final Map<BroomRules.Kind, RegistryObject<EntityType<BroomEntity>>> ENTITIES =
            new EnumMap<>(BroomRules.Kind.class);
    public static final Map<BroomRules.Kind, RegistryObject<Item>> ITEMS =
            new EnumMap<>(BroomRules.Kind.class);
    public static final RegistryObject<Item> BROOM = ModItems.BROOM;
    public static final RegistryObject<Item> HIDDEN_BAT =
            ModItems.ITEMS.register(
                    "hidden_bat", () -> new Item(new Item.Properties().durability(1)));
    public static final RegistryObject<SoundEvent> SWEEP = ModSounds.BROOM_SWEEP;

    static {
        for (BroomRules.Kind kind : BroomRules.Kind.values()) {
            ENTITIES.put(
                    kind,
                    ModProjectiles.ENTITIES.register(
                            kind.id(),
                            () ->
                                    EntityType.Builder.<BroomEntity>of(
                                                    (type, world) ->
                                                            new BroomEntity(type, world, kind),
                                                    MobCategory.MISC)
                                            .sized(.7F, .7F)
                                            .clientTrackingRange(8)
                                            .updateInterval(1)
                                            .build("bewitchment:" + kind.id())));
            ITEMS.put(kind, ModItems.ITEMS.register(kind.id(), () -> new BroomItem(kind)));
        }
    }

    public static void init() {}

    private ModBrooms() {}
}
