package com.bewitchment.entity;

import com.bewitchment.world.LoadedChunks;
import net.minecraft.world.entity.ai.goal.FleeSunGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

/** Vanilla FleeSunGoal requires burning; an Owl should seek shade without it. */
final class OwlShadeGoal extends FleeSunGoal {
    private final LegacyBirdEntity bird;
    OwlShadeGoal(LegacyBirdEntity bird){super(bird,1);this.bird=bird;}
    @Override public boolean canUse(){
        return BirdRules.seeksShade(bird.level().isDay(),bird.level().canSeeSky(bird.blockPosition()),bird.isOrderedToSit(),bird.getTarget()!=null)
                && setWantedPos();
    }
    @Override public boolean canContinueToUse(){
        return bird.level().isDay() && !bird.isOrderedToSit() && bird.getTarget()==null && super.canContinueToUse();
    }
    @Override protected Vec3 getHidePos(){
        BlockPos origin=bird.blockPosition();
        for(int i=0;i<10;i++){
            BlockPos pos=origin.offset(bird.getRandom().nextInt(20)-10,bird.getRandom().nextInt(6)-3,bird.getRandom().nextInt(20)-10);
            if(pos.getY()<bird.level().getMinBuildHeight() || pos.getY()>=bird.level().getMaxBuildHeight() || !LoadedChunks.at(bird.level(), pos) || bird.level().canSeeSky(pos))continue;
            Vec3 target=Vec3.atBottomCenterOf(pos);
            if(bird.level().noCollision(bird,bird.getBoundingBox().move(target.subtract(bird.position()))))return target;
        }
        return null;
    }
}
