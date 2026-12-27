package com.bewitchment.entity;

import net.minecraft.entity.EntityPredicate;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.world.World;

import java.util.UUID;

/** Shared ownership and combat behavior for monsters with a spectral form. */
public abstract class SummonableMonster extends MonsterEntity {
    private static final EntityPredicate ASSIST_TARGET = new EntityPredicate().allowUnseeable();
    protected UUID summoner;

    protected SummonableMonster(EntityType<? extends SummonableMonster> type, World world) {
        super(type, world);
    }

    @Override public void addAdditionalSaveData(CompoundNBT tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("summoner", summoner == null ? "" : summoner.toString());
    }

    @Override public void readAdditionalSaveData(CompoundNBT tag) {
        super.readAdditionalSaveData(tag);
        summoner = FeuerwurmRules.summoner(tag.getString("summoner"));
    }

    @Override public boolean canAttack(LivingEntity target) {
        // NearestAttackableTargetGoal ranks candidates before it calls setTarget.
        return !target.getUUID().equals(summoner) && super.canAttack(target);
    }

    @Override public void setTarget(LivingEntity target) {
        super.setTarget(target != null && target.getUUID().equals(summoner) ? null : target);
    }

    protected final void guardSummoner() {
        if (summoner == null || tickCount % 60 != 0) return;
        PlayerEntity owner = level.getPlayerByUUID(summoner);
        if (owner != null) assistSummoner(owner);
    }

    public final void assistSummoner(PlayerEntity owner) {
        if (!owner.getUUID().equals(summoner)) return;
        LivingEntity attacker = owner.getLastHurtByMob();
        if (validTarget(attacker)) {
            setTarget(attacker);
        } else {
            LivingEntity victim = owner.getLastHurtMob();
            if (validTarget(victim)) setTarget(victim);
        }
    }

    private boolean validTarget(LivingEntity target) {
        return target != null && target.level == level && ASSIST_TARGET.test(this, target);
    }
}
