package com.bewitchment.item;

import com.bewitchment.registry.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.effect.*;
import net.minecraft.world.*;

/** Legacy Thyrsus interaction, executed on the authoritative server. */
public final class ThyrsusItem extends SwordItem {
    public static final Tier TIER=new Tier(){
        public int getUses(){return 72;} public float getSpeed(){return 12;}
        public float getAttackDamageBonus(){return 3;} public int getLevel(){return 1;}
        public int getEnchantmentValue(){return 20;}
        public Ingredient getRepairIngredient(){return Ingredient.of(Items.STICK);}
    };
    public ThyrsusItem(){super(TIER,3,-2.4F,new Item.Properties().tab(ModItems.TAB));}
    @Override public InteractionResult interactLivingEntity(ItemStack stack,Player player,LivingEntity target,InteractionHand hand){
        if(!player.level.isClientSide){
            if(target instanceof Animal)((Animal)target).setInLove(null);
            if(target instanceof TamableAnimal)((TamableAnimal)target).tame(player);
            stack.hurtAndBreak(6,player,e->e.broadcastBreakEvent(hand));
        }
        return InteractionResult.sidedSuccess(player.level.isClientSide);
    }
    public static boolean nauseates(boolean playerTarget,boolean playerAttacker,int roll){return !(playerTarget && playerAttacker) && roll>=0 && roll<10;}
    @Override public boolean hurtEnemy(ItemStack stack,LivingEntity target,LivingEntity attacker){
        if(!target.level.isClientSide && nauseates(target instanceof Player,attacker instanceof Player,attacker.getRandom().nextInt(100))){
            target.addEffect(new MobEffectInstance(MobEffects.CONFUSION,100,0,false,false));
            stack.hurtAndBreak(6,attacker,e->e.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        }
        return super.hurtEnemy(stack,target,attacker);
    }
}
