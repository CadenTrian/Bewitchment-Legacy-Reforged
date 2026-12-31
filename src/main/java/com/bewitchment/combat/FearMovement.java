package com.bewitchment.combat;

import net.minecraft.util.RandomSource;
import com.bewitchment.Bewitchment;
import com.bewitchment.registry.ModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Legacy random horizontal movement, applied once on the authoritative server. */
@Mod.EventBusSubscriber(modid = Bewitchment.MOD_ID)
public final class FearMovement {
    public static Vec3 jitter(Vec3 motion, RandomSource random) {
        return motion.add(random.nextGaussian() / 4.0, 0, random.nextGaussian() / 4.0);
    }
    @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)
                || !player.isAlive() || !player.hasEffect(ModEffects.FEAR.get())) return;
        player.setDeltaMovement(jitter(player.getDeltaMovement(), player.getRandom()));
        player.connection.send(new ClientboundSetEntityMotionPacket(player));
    }
    private FearMovement() {}
}
