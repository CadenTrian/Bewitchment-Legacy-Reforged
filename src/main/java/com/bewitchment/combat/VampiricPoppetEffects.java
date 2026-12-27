package com.bewitchment.combat;

import com.bewitchment.Bewitchment;
import com.bewitchment.item.PoppetItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class VampiricPoppetEffects {
    private static final ThreadLocal<Boolean> REDIRECTING = ThreadLocal.withInitial(() -> false);
    public static boolean transfer(float amount, java.util.function.BooleanSupplier damageTarget) {
        if (!Float.isFinite(amount) || amount <= 0 || REDIRECTING.get()) return false;
        REDIRECTING.set(true);
        try { return damageTarget.getAsBoolean(); }
        finally { REDIRECTING.remove(); }
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void damage(LivingDamageEvent event) {
        if (event.isCanceled() || !(event.getEntityLiving() instanceof Player player)
                || !(player.level instanceof ServerLevel level) || !Float.isFinite(event.getAmount())
                || event.getAmount() <= 0 || REDIRECTING.get()) return;
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            var stack = player.getInventory().getItem(slot);
            var bound = PoppetItem.binding(stack);
            if (!PoppetItem.usable(stack, PoppetItem.Kind.VAMPIRIC, bound) || player.getUUID().equals(bound)) continue;
            if (!(level.getEntity(bound) instanceof LivingEntity target) || !target.isAlive()) continue;
            if (transfer(event.getAmount(), () -> target.hurt(event.getSource(), event.getAmount()))) {
                PoppetItem.spend(stack, PoppetItem.Kind.VAMPIRIC, bound);
                player.getInventory().setChanged();
                event.setAmount(0);
                player.playSound(net.minecraft.sounds.SoundEvents.WITCH_DRINK, 2, 1);
                return;
            }
        }
    }
    private VampiricPoppetEffects() {}
}
