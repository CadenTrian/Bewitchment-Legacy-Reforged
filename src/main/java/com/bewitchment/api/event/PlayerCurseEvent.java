package com.bewitchment.api.event;

import com.bewitchment.machine.CurseData.Kind;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.*;

/** Posted before a cast consumes reflection wards or changes curse state. Duration is in days. */
@Cancelable
public final class PlayerCurseEvent extends Event {
    private final ServerPlayer caster;
    private ServerPlayer target;
    private Kind curse;
    private int days;
    public PlayerCurseEvent(ServerPlayer caster,ServerPlayer target,Kind curse,int days){this.caster=caster;this.target=target;this.curse=curse;this.days=days;}
    public ServerPlayer getCaster(){return caster;}
    public ServerPlayer getTarget(){return target;}
    public void setTarget(ServerPlayer target){this.target=target;}
    public Kind getCurse(){return curse;}
    public void setCurse(Kind curse){this.curse=curse;}
    public int getDays(){return days;}
    public void setDays(int days){this.days=days;}
}

