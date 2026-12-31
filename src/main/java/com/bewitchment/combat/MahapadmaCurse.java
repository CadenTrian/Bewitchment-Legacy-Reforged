package com.bewitchment.combat;

import com.bewitchment.world.LoadedChunks;
import com.bewitchment.machine.CurseData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import java.util.*;
import java.util.function.Predicate;

public final class MahapadmaCurse {
    public static boolean consume(CurseData data,boolean alive,boolean spectator){return alive && !spectator && data.remove(CurseData.Kind.MAHAPADMA);}
    public static List<BlockPos> candidates(BlockPos center,Predicate<BlockPos> allowed){
        List<BlockPos> result=new ArrayList<>();
        for(BlockPos pos:BlockPos.betweenClosed(center.offset(-1,-2,-1),center.offset(1,2,1)))if(allowed.test(pos))result.add(pos.immutable());
        return result;
    }
    private static boolean allowed(ServerLevel world,Player player,BlockPos pos){
        return pos.getY()>=world.getMinBuildHeight() && pos.getY()<world.getMaxBuildHeight() && LoadedChunks.at(world, pos)
            && world.getBlockState(pos).getMaterial().isReplaceable() && player.getAbilities().mayBuild
            && world.mayInteract(player,pos) && player.mayUseItemAt(pos,Direction.DOWN,ItemStack.EMPTY);
    }
    public static void apply(Player player){
        if(!(player.level instanceof ServerLevel) || !player.isAlive() || player.isSpectator())return;
        ServerLevel world=(ServerLevel)player.level;
        for(BlockPos pos:candidates(player.blockPosition(),p->allowed(world,player,p)))if(allowed(world,player,pos))
            world.setBlockAndUpdate(pos,(player.getRandom().nextBoolean()?Blocks.PACKED_ICE:Blocks.ICE).defaultBlockState());
        player.hurt(DamageSource.MAGIC,(float)Integer.MAX_VALUE);
    }
    private MahapadmaCurse(){}
}
