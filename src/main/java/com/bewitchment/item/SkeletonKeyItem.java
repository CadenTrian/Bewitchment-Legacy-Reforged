package com.bewitchment.item;

import com.bewitchment.config.ToolConfig;
import com.bewitchment.combat.LevelPayment;
import com.bewitchment.registry.ModItems;
import net.minecraft.world.level.block.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;

/** A bypass is paid only after the final lock event accepts it. */
public final class SkeletonKeyItem extends Item {
    public static final int LEVEL_COST=10;
    public SkeletonKeyItem(){super(new Properties().tab(ModItems.TAB).durability(10).setNoRepair());}
    @Override public int getMaxDamage(ItemStack stack){return ToolConfig.SKELETON_KEY_USES.get();}
    @Override public boolean isEnchantable(ItemStack stack){return false;}
    @Override public boolean isValidRepairItem(ItemStack stack,ItemStack repair){return false;}
    @Override public boolean isBookEnchantable(ItemStack stack,ItemStack book){return false;}
    @Override public boolean canApplyAtEnchantingTable(ItemStack stack,Enchantment enchantment){return false;}
    public static int cost(Block block){
        if(block instanceof BaseEntityBlock)return 1000;
        if(block instanceof TrapDoorBlock)return 750;
        if(block instanceof DoorBlock)return 500;
        return 250;
    }
    public static ItemStack carried(Player player){
        for(int i=0;i<player.getInventory().getContainerSize();i++){
            ItemStack stack=player.getInventory().getItem(i);
            if(!stack.isEmpty() && stack.getItem() instanceof SkeletonKeyItem)return stack;
        }
        return ItemStack.EMPTY;
    }
    public static ItemStack powerSource(Player player,int cost){
        for(int i=0;i<player.getInventory().getContainerSize();i++){
            ItemStack stack=player.getInventory().getItem(i);
            if(canPower(stack,cost))return stack;
        }
        return ItemStack.EMPTY;
    }
    public static boolean canPower(ItemStack book,int cost){return cost>0 && !book.isEmpty() && book.getItem() instanceof GrimoireMagiaItem && GrimoireMagiaItem.power(book)>=cost;}
    public static boolean canPay(int levels,ItemStack key,ItemStack book,int cost){
        return levels>=LEVEL_COST && !key.isEmpty() && key.getItem() instanceof SkeletonKeyItem && canPower(book,cost);
    }
    public static boolean pay(Player player,ItemStack key,int cost){
        return payment(player, key, powerSource(player, cost), cost).getAsBoolean();
    }

    /** Capture the actual stacks before LockCheckedEvent, then recheck after each Forge callback. */
    public static java.util.function.BooleanSupplier payment(
            Player player, ItemStack key, ItemStack book, int cost) {
        var keyBefore = key.copy();
        var bookBefore = book.copy();
        return () -> {
            if (!LevelPayment.charge(player, LEVEL_COST, () ->
                    canPay(player.experienceLevel, key, book, cost)
                            && carried(player) == key && powerSource(player, cost) == book
                            && ItemStack.matches(key, keyBefore) && ItemStack.matches(book, bookBefore)))
                return false;
            GrimoireMagiaItem.drain(book, cost);
            key.hurtAndBreak(1, player, e -> {});
            player.getInventory().setChanged();
            return true;
        };
    }
}
