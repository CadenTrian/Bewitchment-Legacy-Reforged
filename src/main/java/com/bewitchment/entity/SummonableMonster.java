package com.bewitchment.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.UUID;

/** Owner and combat behavior shared by monsters that also have a spectral form. */
public abstract class SummonableMonster extends Monster implements SpectralCreature {
    protected UUID summoner;

    protected SummonableMonster(EntityType<? extends SummonableMonster> type, Level level) {
        super(type, level);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("summoner", summoner == null ? "" : summoner.toString());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        summoner = FeuerwurmRules.summoner(tag.getString("summoner"));
    }

    @Override
    public int getExperienceReward() {
        return spectral() ? 0 : super.getExperienceReward();
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        // Filter before nearest-target goals rank players, even when the owner is closest.
        return !isSummoner(target) && super.canAttack(target);
    }

    @Override
    public void setTarget(LivingEntity target) {
        super.setTarget(isSummoner(target) ? null : target);
    }

    @Override
    public LivingEntity getTarget() {
        // A later listener at the same priority can still change the event's final target.
        var target = super.getTarget();
        return isSummoner(target) ? null : target;
    }

    public final boolean isSummoner(LivingEntity target) {
        return target != null && target.getUUID().equals(summoner);
    }

    protected final void guardSummoner() {
        if (summoner == null || tickCount % 60 != 0) return;
        Player owner = level().getPlayerByUUID(summoner);
        if (owner == null) return;
        LivingEntity attacker = owner.getLastHurtByMob();
        if (validTarget(attacker)) {
            setTarget(attacker);
        } else {
            LivingEntity victim = owner.getLastHurtMob();
            if (validTarget(victim)) setTarget(victim);
        }
    }

    private boolean validTarget(LivingEntity target) {
        return target != null
                && target != this
                && target.level() == level()
                && target.isAlive()
                && canAttack(target);
    }
}
