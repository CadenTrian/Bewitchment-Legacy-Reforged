package com.bewitchment.registry;

import com.bewitchment.entity.MetalArrowEntity;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.core.dispenser.*;
import net.minecraft.core.Position;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.*;

public final class ModProjectiles {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "bewitchment");
    public static final RegistryObject<EntityType<MetalArrowEntity>> METAL_ARROW = ENTITIES.register("silver_arrow", () ->
            EntityType.Builder.<MetalArrowEntity>of(MetalArrowEntity::new, MobCategory.MISC).sized(0.5F, 0.5F)
                    .clientTrackingRange(4).updateInterval(20).build("bewitchment:silver_arrow"));
    public static void setup() {
        DispenserBlock.registerBehavior(ModItems.SILVER_ARROW.get(), dispenser(false));
        DispenserBlock.registerBehavior(ModItems.COLD_IRON_ARROW.get(), dispenser(true));
    }
    private static AbstractProjectileDispenseBehavior dispenser(boolean coldIron) {
        return new AbstractProjectileDispenseBehavior() {
            @Override protected Projectile getProjectile(Level world, Position pos, ItemStack stack) {
                MetalArrowEntity arrow = new MetalArrowEntity(METAL_ARROW.get(), world);
                arrow.setPos(pos.x(), pos.y(), pos.z()); arrow.setColdIron(coldIron);
                arrow.pickup = AbstractArrow.Pickup.ALLOWED; return arrow;
            }
        };
    }
    private ModProjectiles() {}
}
