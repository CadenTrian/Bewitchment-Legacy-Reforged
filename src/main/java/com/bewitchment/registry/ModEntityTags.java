package com.bewitchment.registry;

import com.bewitchment.Bewitchment;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public final class ModEntityTags {
    public static final TagKey<EntityType<?>> SALT_BARRIER_BLOCKED = tag("salt_barrier_blocked");
    public static final TagKey<EntityType<?>> SILVER_WEAK = tag("silver_weakness");
    public static final TagKey<EntityType<?>> COLD_IRON_WEAK = tag("cold_iron_weakness");
    public static final TagKey<EntityType<?>> WEREWOLVES = tag("werewolves");

    public static final TagKey<EntityType<?>> DEMONS = tag("demons");
    public static final TagKey<EntityType<?>> SPIRITS = tag("spirits");
    public static final TagKey<EntityType<?>> WOLFSBANE_WEAKNESS = tag("wolfsbane_weakness");
    public static final TagKey<EntityType<?>> DEVIANTS_DECOMPOSURE_WEAKNESS =
            tag("deviants_decomposure_weakness");

    private static TagKey<EntityType<?>> tag(String name) {
        return TagKey.create(
                Registries.ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(Bewitchment.MOD_ID, name));
    }

    private ModEntityTags() {}
}
