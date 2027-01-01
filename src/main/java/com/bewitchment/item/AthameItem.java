package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;

public final class AthameItem extends SwordItem {
    public AthameItem() { super(ModItemTier.SILVER, 3, -2.4F, new Item.Properties()); }
    @Override public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (target instanceof EnderMan && attacker instanceof Player) {
            if (!target.level().isClientSide) {
                target.hurt(attacker.damageSources().playerAttack((Player) attacker), 20);
                stack.hurtAndBreak(50, attacker, entity -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
            }
            return true;
        }
        return super.hurtEnemy(stack, target, attacker);
    }
}
