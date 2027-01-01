package com.bewitchment.entity;

import com.bewitchment.world.DemonPledges;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.BossEvent;
import net.minecraft.server.level.*;
import java.util.*;

/** Shared legacy boss bar; concrete greater demons supply their patron and behavior. */
public abstract class GreaterDemonEntity extends Monster implements Pledgeable {
    private final Set<ServerPlayer> tracking=new HashSet<>();
    private final ServerBossEvent boss=new ServerBossEvent(getDisplayName(),BossEvent.BossBarColor.RED,BossEvent.BossBarOverlay.PROGRESS);
    protected GreaterDemonEntity(EntityType<? extends GreaterDemonEntity> type,Level world){super(type,world);boss.setDarkenScreen(false);}
    public static float healthFraction(float health,float maximum){
        if(!Float.isFinite(health) || !Float.isFinite(maximum) || maximum<=0)return 0;
        return Math.max(0,Math.min(1,health/maximum));
    }
    public static boolean showBar(boolean tracked,boolean alive,boolean pledged){return tracked && alive && !pledged;}
    private void refresh(ServerPlayer player){
        if(!(level() instanceof ServerLevel))return;
        boolean pledged=DemonPledges.get((ServerLevel)level()).has(player.getUUID(),patron());
        if(showBar(tracking.contains(player),isAlive() && !isRemoved(),pledged))boss.addPlayer(player);else boss.removePlayer(player);
    }
    @Override public void startSeenByPlayer(ServerPlayer player){super.startSeenByPlayer(player);tracking.add(player);refresh(player);}
    @Override public void stopSeenByPlayer(ServerPlayer player){super.stopSeenByPlayer(player);tracking.remove(player);boss.removePlayer(player);}
    @Override public void pledgeChanged(Player player,boolean pledged){if(player instanceof ServerPlayer)refresh((ServerPlayer)player);}
    @Override public void tick(){
        super.tick();if(level().isClientSide)return;
        boss.setName(getDisplayName());boss.setProgress(healthFraction(getHealth(),getMaxHealth()));
        // Includes operator changes and revocations affecting other instances of this patron.
        for(ServerPlayer player:new ArrayList<>(tracking)){
            if(player.hasDisconnected() || player.level()!=level()){tracking.remove(player);boss.removePlayer(player);}else refresh(player);
        }
    }
    @Override public void die(DamageSource source){boss.removeAllPlayers();tracking.clear();super.die(source);}
    @Override public void remove(RemovalReason reason){boss.removeAllPlayers();tracking.clear();super.remove(reason);}
}


