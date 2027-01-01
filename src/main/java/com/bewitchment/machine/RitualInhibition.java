package com.bewitchment.machine;

import com.bewitchment.Bewitchment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Server-owned Failure state. Player persistent data saves it without per-tick packets. */
@Mod.EventBusSubscriber(modid=Bewitchment.MOD_ID)
public final class RitualInhibition {
    public static final int DURATION=24000;
    static final String KEY="bewitchment:ritual_inhibition";
    static int remaining(CompoundTag state){return Math.max(0,Math.min(DURATION,state.getInt("remaining")));}
    static boolean blocked(CompoundTag state){return remaining(state)>0 || state.getBoolean("blocked");}
    static void reset(CompoundTag data){
        CompoundTag state=new CompoundTag();state.putInt("remaining",DURATION);state.putBoolean("blocked",true);data.put(KEY,state);
    }
    static void advance(CompoundTag data){
        if(!data.contains(KEY))return;
        CompoundTag state=data.getCompound(KEY);int time=remaining(state);
        // Legacy clears canRitual on the tick after its countdown reaches zero.
        if(time==0){data.remove(KEY);return;}
        state.putInt("remaining",time-1);state.putBoolean("blocked",true);
    }
    static void copy(CompoundTag original,CompoundTag replacement){
        replacement.remove(KEY);
        if(original.contains(KEY,10))replacement.put(KEY,original.getCompound(KEY).copy());
    }
    public static boolean blocked(Player player){return blocked(player.getPersistentData().getCompound(KEY));}
    public static void apply(LivingEntity target){
        if(!(target instanceof Player) || !(target.level() instanceof ServerLevel) || !target.isAlive() || target.isSpectator())return;
        reset(target.getPersistentData());
        ((ServerLevel)target.level()).sendParticles(ParticleTypes.LARGE_SMOKE,target.getX(),target.getY(),target.getZ(),100,.5,1,.5,.05);
    }
    @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event){
        if(event.phase==TickEvent.Phase.END && !event.player.level().isClientSide)advance(event.player.getPersistentData());
    }
    @SubscribeEvent public static void clone(PlayerEvent.Clone event){
        if(!event.getEntity().level().isClientSide)copy(event.getOriginal().getPersistentData(),event.getEntity().getPersistentData());
    }
    private RitualInhibition(){}
}

