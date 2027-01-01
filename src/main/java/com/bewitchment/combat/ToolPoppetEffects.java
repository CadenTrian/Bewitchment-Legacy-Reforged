package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.PoppetItem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.common.Mod;
import java.util.*;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class ToolPoppetEffects {
    private static final Map<Player, Map<InteractionHand, ItemStack>> BROKEN = new WeakHashMap<>();
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void broken(PlayerDestroyItemEvent event) {
        var player = event.getEntity();
        var original = event.getOriginal();
        if (player.level().isClientSide || event.getHand() == null || original.isEmpty()
                || !original.isDamageableItem() || original.getCount() != 1 || original.getItem() instanceof PoppetItem) return;
        for (var frame : player.level().getEntitiesOfClass(net.minecraft.world.entity.decoration.ItemFrame.class,
                new net.minecraft.world.phys.AABB(player.getX()-5, player.getY()-5, player.getZ()-5,
                        player.getX()+5, player.getY()+5, player.getZ()+5))) {
            if (ItemStack.matches(frame.getItem(), original)) return;
        }
        var restored = original.copy();
        restored.setDamageValue(Math.min(restored.getDamageValue(), restored.getMaxDamage()-1));
        BROKEN.computeIfAbsent(player, key -> new EnumMap<>(InteractionHand.class)).putIfAbsent(event.getHand(), restored);
    }
    @SubscribeEvent
    public static void finish(TickEvent.PlayerTickEvent event) {
        var player = event.player;
        if (player.level().isClientSide || event.phase != TickEvent.Phase.END) return;
        var pending = BROKEN.remove(player);
        if (pending == null || !player.isAlive()) return;
        for (var entry : pending.entrySet()) {
            if (!player.getItemInHand(entry.getKey()).isEmpty()) continue;
            if (PoppetEffects.spend(player, PoppetItem.Kind.TOOL)) {
                player.setItemInHand(entry.getKey(), entry.getValue());
                player.getInventory().setChanged();
                player.playSound(net.minecraft.sounds.SoundEvents.EVOKER_CAST_SPELL, 5, 1);
            }
        }
    }
    private ToolPoppetEffects() {}
}
