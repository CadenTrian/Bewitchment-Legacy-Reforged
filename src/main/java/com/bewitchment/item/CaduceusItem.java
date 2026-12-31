package com.bewitchment.item;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.network.chat.Component;

import com.bewitchment.Bewitchment;
import com.bewitchment.entity.FeuerwurmEntity;
import com.bewitchment.registry.ModCreatures;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.effect.*;
import net.minecraft.world.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.Difficulty;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=Bewitchment.MOD_ID)
public final class CaduceusItem extends Item {
    public CaduceusItem(){super(new Item.Properties().tab(ModItems.TAB).durability(CaduceusRules.DURABILITY).setNoRepair());}
    @Override public boolean isEnchantable(ItemStack stack){return false;}
    @Override public boolean isValidRepairItem(ItemStack stack,ItemStack repair){return false;}
    @Override public boolean isBookEnchantable(ItemStack stack,ItemStack book){return false;}
    @Override public boolean canApplyAtEnchantingTable(ItemStack stack,Enchantment enchantment){return false;}
    private static boolean fits(ServerLevel world,FeuerwurmEntity entity){
        AABB box=entity.getBoundingBox();
        return CaduceusRules.fits(box,world.getWorldBorder().getMinX(),world.getWorldBorder().getMaxX(),world.getWorldBorder().getMinZ(),world.getWorldBorder().getMaxZ(),world.getMinBuildHeight(),world.getMaxBuildHeight())
            && LoadedChunks.cover(world, new BlockPos(box.minX,box.minY,box.minZ),new BlockPos(box.maxX,box.maxY,box.maxZ))
            && world.noCollision(entity) && !world.containsAnyLiquid(box);
    }
    @Override public InteractionResult useOn(UseOnContext context){
        Player player=context.getPlayer();if(player==null)return InteractionResult.PASS;
        InteractionHand hand=context.getHand();ItemStack held=context.getItemInHand();
        if(player.getCooldowns().isOnCooldown(this))return InteractionResult.FAIL;
        if(context.getLevel().isClientSide)return InteractionResult.SUCCESS;
        ServerLevel world=(ServerLevel)context.getLevel();BlockPos pos=context.getClickedPos();
        if(!player.getAbilities().mayBuild || !world.mayInteract(player,pos) || !player.mayUseItemAt(pos.relative(context.getClickedFace()),context.getClickedFace(),held))return InteractionResult.FAIL;
        if(world.getDifficulty()==Difficulty.PEACEFUL){player.displayClientMessage(Component.translatable("item.bewitchment.caduceus.peaceful"),true);return InteractionResult.FAIL;}
        LivingEntity target=player.getLastHurtByMob()!=null?player.getLastHurtByMob():player.getLastHurtMob();
        int spawned=CaduceusRules.spawn(world.random.nextInt(3),()->{
            FeuerwurmEntity entity=ModCreatures.FEUERWURM.get().create(world);if(entity==null)return null;
            entity.summon(player.getUUID(),CaduceusRules.LIFETIME,world.random.nextInt(9));
            if(target!=null && target.isAlive())entity.setTarget(target);
            entity.moveTo(pos.getX()+world.random.nextGaussian()*.8,pos.getY()+1,pos.getZ()+world.random.nextGaussian()*.8,0,0);
            return entity;
        },entity->fits(world,entity) && world.addFreshEntity(entity));
        if(spawned==0){player.displayClientMessage(Component.translatable("item.bewitchment.caduceus.blocked"),true);return InteractionResult.FAIL;}
        player.getCooldowns().addCooldown(this,CaduceusRules.COOLDOWN);
        held.hurtAndBreak(1,player,e->e.broadcastBreakEvent(hand));
        return InteractionResult.CONSUME;
    }
    @SubscribeEvent(priority=EventPriority.NORMAL)
    public static void rescue(LivingDeathEvent event){
        if(event.isCanceled() || !(event.getEntity() instanceof Player) || event.getEntity().level.isClientSide)return;
        Player player=(Player)event.getEntity();
        InteractionHand hand=CaduceusRules.rescueHand(player.getMainHandItem().getItem() instanceof CaduceusItem,player.getOffhandItem().getItem() instanceof CaduceusItem);
        if(hand==null)return;
        event.setCanceled(true);player.setHealth(CaduceusRules.rescueHealth(player.getMaxHealth()));
        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION,200,0));
        player.getItemInHand(hand).hurtAndBreak(CaduceusRules.RESCUE_COST,player,e->e.broadcastBreakEvent(hand));
    }
}


