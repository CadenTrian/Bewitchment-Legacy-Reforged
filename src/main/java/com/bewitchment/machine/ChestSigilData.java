package com.bewitchment.machine;

import com.bewitchment.machine.SigilKind;
import net.minecraft.nbt.*;
import java.util.*;

/** Server-owned targeting and shared, loaded-tick cooldown. Never sent with inventory packets. */
public final class ChestSigilData {
    private SigilKind kind;
    private int cooldown;
    private final Set<UUID> players=new HashSet<>();
    public SigilKind kind(){return kind;}
    public int cooldown(){return cooldown;}
    public boolean install(SigilKind next,UUID installer){if(kind!=null || next==null || installer==null)return false;kind=next;players.clear();players.add(installer);cooldown=0;return true;}
    public static UUID parse(String value){if(value==null)return null;try{UUID id=UUID.fromString(value);return id.toString().equalsIgnoreCase(value)?id:null;}catch(IllegalArgumentException ex){return null;}}
    public boolean toggle(String value){UUID id=parse(value);if(kind==null || id==null)return false;if(!players.remove(id))players.add(id);return true;}
    public boolean targets(UUID player){return player!=null && kind!=null && players.contains(player)==kind.positive;}
    public boolean trigger(UUID player){if(cooldown>0 || !targets(player))return false;cooldown=kind.cooldown;return true;}
    public void tick(){if(cooldown>0)cooldown--;}
    public CompoundTag save(){
        CompoundTag tag=new CompoundTag();tag.putString("sigil",kind==null?"":kind.id());tag.putInt("cooldown",cooldown);
        ListTag list=new ListTag();players.stream().map(UUID::toString).sorted().forEach(id->list.add(StringTag.valueOf(id)));tag.put("playerList",list);return tag;
    }
    public void load(CompoundTag tag){
        players.clear();kind=SigilKind.fromId(tag.getString("sigil"));cooldown=kind==null?0:Math.max(0,Math.min(kind.cooldown,tag.getInt("cooldown")));
        if(kind==null)return;
        ListTag list=tag.getList("playerList",8);for(int i=0;i<list.size();i++){UUID id=parse(list.getString(i));if(id!=null)players.add(id);}
    }
}
