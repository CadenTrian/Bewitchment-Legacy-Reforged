package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.DroppedItemOwnership;
import com.bewitchment.item.KillContractItem;
import com.bewitchment.machine.DonationContractData;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;
import java.util.UUID;

@Mod.EventBusSubscriber(modid=Bewitchment.MOD_ID)
public final class DonationContractTasks {
    public static boolean pickupAllowed(UUID owner,UUID player,boolean delayed){return !delayed && player!=null && (owner==null || owner.equals(player));}
    public static int donateFirst(net.minecraft.world.Container inventory,UUID owner,ItemStack offered){
        return donateFirst(inventory, owner, offered, null);
    }
    private static int donateFirst(net.minecraft.world.Container inventory, UUID owner, ItemStack offered, ItemEntity drop) {
        boolean checkedTarget = drop == null;
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack contract = inventory.getItem(i);
            if (KillContractItem.donationData(contract) == null) continue;
            // Only inspect the serialized target when a donation contract is present.
            if (!checkedTarget) {
                if (!pickupAllowed(DroppedItemOwnership.pickupTarget(drop), owner, drop.hasPickUpDelay())) return 0;
                checkedTarget = true;
            }
            int consumed = DonationContractData.donate(contract.getTag(), owner, offered);
            if (consumed > 0) return consumed;
        }
        return 0;
    }
    @SubscribeEvent(priority=EventPriority.LOWEST) public static void pickup(EntityItemPickupEvent event){
        Player player=event.getEntity();ItemEntity entity=event.getItem();
        if(event.isCanceled() || player.level().isClientSide || !player.isAlive() || player.isSpectator() || entity.hasPickUpDelay())return;
        // Mutate the existing stack: vanilla playerTouch retains this same reference across the hook.
        if(donateFirst(player.getInventory(),player.getUUID(),entity.getItem(),entity)>0){player.getInventory().setChanged();if(entity.getItem().isEmpty()){event.setCanceled(true);entity.discard();}}
    }
    private DonationContractTasks(){}
}

