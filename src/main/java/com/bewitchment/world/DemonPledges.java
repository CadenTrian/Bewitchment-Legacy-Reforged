package com.bewitchment.world;

import com.bewitchment.machine.ChestSigilData;
import net.minecraft.nbt.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import java.util.*;

/** Server-wide allegiance, stored in the Overworld so travel and respawn preserve it. */
public final class DemonPledges extends SavedData {
    public static final String ID="bewitchment_demon_pledges";
    public enum Patron {
        BAPHOMET("baphomet"), LEONARD("leonard");
        public final String id;
        Patron(String id){this.id=id;}
        public static Patron parse(String id){for(Patron patron:values())if(patron.id.equals(id))return patron;return null;}
    }
    private final EnumMap<Patron,Set<UUID>> players=new EnumMap<>(Patron.class);
    public DemonPledges(){for(Patron patron:Patron.values())players.put(patron,new HashSet<>());}
    public static DemonPledges get(ServerLevel world){return world.getServer().overworld().getDataStorage().computeIfAbsent(DemonPledges::fromTag,DemonPledges::new,ID);}
    public static DemonPledges fromTag(CompoundTag tag){var data=new DemonPledges();data.load(tag);return data;}
    public boolean has(UUID player,Patron patron){return player!=null && patron!=null && players.get(patron).contains(player);}
    public boolean add(UUID player,Patron patron){if(player==null || patron==null)return false;boolean changed=players.get(patron).add(player);if(changed)setDirty();return changed;}
    public boolean remove(UUID player,Patron patron){if(player==null || patron==null)return false;boolean changed=players.get(patron).remove(player);if(changed)setDirty();return changed;}
    public Set<Patron> patrons(UUID player){EnumSet<Patron> result=EnumSet.noneOf(Patron.class);for(Patron patron:Patron.values())if(has(player,patron))result.add(patron);return Collections.unmodifiableSet(result);}
    public int clear(UUID player){int count=0;for(Patron patron:Patron.values())if(remove(player,patron))count++;return count;}
    @Override public CompoundTag save(CompoundTag tag){
        tag.putInt("version",1);ListTag list=new ListTag();
        for(Patron patron:Patron.values()){
            CompoundTag entry=new CompoundTag();entry.putString("demon",patron.id);ListTag members=new ListTag();
            players.get(patron).stream().map(UUID::toString).sorted().forEach(id->members.add(StringTag.valueOf(id)));
            entry.put("players",members);list.add(entry);
        }
        tag.put("demonPledges",list);return tag;
    }
    public void load(CompoundTag tag){
        players.values().forEach(Set::clear);
        if(!tag.contains("version",3) || tag.getInt("version")!=1)return;
        ListTag list=tag.getList("demonPledges",10);
        for(int i=0;i<list.size();i++){
            CompoundTag entry=list.getCompound(i);Patron patron=Patron.parse(entry.getString("demon"));if(patron==null)continue;
            ListTag members=entry.getList("players",8);
            for(int j=0;j<members.size();j++){UUID id=ChestSigilData.parse(members.getString(j));if(id!=null)players.get(patron).add(id);}
        }
    }
}
