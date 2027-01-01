package com.bewitchment.combat;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import java.util.*;
import java.util.function.*;

public final class EverflameCurse {
    public static final int RADIUS=2;
    public static boolean ignitionRoll(double roll){return roll>=0 && roll<.1;}
    public static boolean eligible(boolean loaded,boolean air,boolean flammable,boolean mayBuild,boolean mayInteract){return loaded && air && flammable && mayBuild && mayInteract;}
    public static List<BlockPos> candidates(BlockPos center,DoubleSupplier random,Predicate<BlockPos> eligible){
        List<BlockPos> result=new ArrayList<>();
        for(BlockPos pos:BlockPos.betweenClosed(center.offset(-RADIUS,-RADIUS,-RADIUS),center.offset(RADIUS,RADIUS,RADIUS)))
            if(ignitionRoll(random.getAsDouble()) && eligible.test(pos))result.add(pos.immutable());
        return result;
    }
    private static boolean allowed(ServerLevel world,Player player,BlockPos pos){
        if(!LoadedChunks.at(world, pos) || pos.getY()<world.getMinBuildHeight() || pos.getY()>=world.getMaxBuildHeight())return false;
        return eligible(true,world.isEmptyBlock(pos),world.getBlockState(pos.below()).isFlammable(world,pos.below(),Direction.UP),
            player.getAbilities().mayBuild,world.mayInteract(player,pos) && player.mayUseItemAt(pos,Direction.DOWN,ItemStack.EMPTY));
    }
    public static void apply(Player player){
        if(!(player.level() instanceof ServerLevel) || !player.isAlive() || player.isSpectator())return;
        ServerLevel world=(ServerLevel)player.level();
        for(BlockPos pos:candidates(player.blockPosition(),()->player.getRandom().nextDouble(),p->allowed(world,player,p)))
            if(allowed(world,player,pos))world.setBlockAndUpdate(pos,Blocks.FIRE.defaultBlockState());
    }
    private EverflameCurse(){}
}

