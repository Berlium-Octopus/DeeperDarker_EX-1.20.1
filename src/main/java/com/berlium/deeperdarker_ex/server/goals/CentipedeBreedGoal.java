package com.berlium.deeperdarker_ex.server.goals;

import com.berlium.deeperdarker_ex.util.CentipedeHelper;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import java.util.EnumSet;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;

public class CentipedeBreedGoal extends Goal {
    private static final TargetingConditions PARTNER_TARGETING = TargetingConditions.forNonCombat().range(8.0).ignoreLineOfSight();
    private final SculkCentipede sculkCentipede;
    protected final Level level;
    @Nullable
    protected SculkCentipede partner;
    private int loveTime;
    private final double speedModifier;


    public CentipedeBreedGoal(PathfinderMob sculkCentipede, double d, double speedModifier) {
        this.sculkCentipede = (SculkCentipede) sculkCentipede;
        this.level = sculkCentipede.level();
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    private static boolean inLove(SculkCentipede c) {
        return ((CentipedeHelper) c).deeperdarker_ex$isInLove();
    }

    @Override
    public boolean canUse() {
        if (!inLove(this.sculkCentipede)) return false;
        this.partner = this.getFreePartner();
        return this.partner != null && !((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$hasEgg();
    }

    @Override
    public boolean canContinueToUse() {
        return this.partner != null && this.partner.isAlive() && inLove(this.sculkCentipede) && inLove(this.partner) && this.loveTime < 60;
    }

    @Nullable
    private SculkCentipede getFreePartner() {
        List<SculkCentipede> list = this.level.getNearbyEntities(SculkCentipede.class, PARTNER_TARGETING, this.sculkCentipede, this.sculkCentipede.getBoundingBox().inflate(8.0));
        double d = Double.MAX_VALUE;
        SculkCentipede sculkcentipede = null;
        for (SculkCentipede sculkcentipede2 : list) {
            double dist = this.sculkCentipede.distanceToSqr(sculkcentipede2);
            if (((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$canMate(sculkcentipede2) && dist < d) {
                sculkcentipede = sculkcentipede2;
                d = dist;
            }
        }
        return sculkcentipede;
    }

    @Override
    public void stop() {
        this.partner = null;
        this.loveTime = 0;
    }

    @Override
    public void tick() {
        this.sculkCentipede.getLookControl().setLookAt(this.partner, 10.0F, this.sculkCentipede.getMaxHeadXRot());
        this.sculkCentipede.getNavigation().moveTo(this.partner, this.speedModifier);
        this.loveTime++;
        if (this.loveTime >= this.adjustedTickDelay(60) && this.sculkCentipede.distanceToSqr(this.partner) < 9.0) {
            this.breed();
        }
    }

    protected void breed() {
        ServerLevel server = (ServerLevel) this.level;

        ServerPlayer serverPlayer = ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$getLoveCause();
        if (serverPlayer == null && ((CentipedeHelper) this.partner).deeperdarker_ex$getLoveCause() != null) {
            serverPlayer = ((CentipedeHelper) this.partner).deeperdarker_ex$getLoveCause();
        };

        if (serverPlayer != null) {
            ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$setLoveCause(serverPlayer);
            serverPlayer.awardStat(Stats.ANIMALS_BRED);
        }
        // HMM it's 10 mins i think idk
        ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$setHasEgg(true);
        ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$setAge(6000);
        ((CentipedeHelper) this.partner).deeperdarker_ex$setAge(6000);
        ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$resetLove();
        ((CentipedeHelper) this.partner).deeperdarker_ex$resetLove();
        // I thought this was called Dommoblot it's DoMobLoot :skull:

        server.broadcastEntityEvent(this.sculkCentipede, (byte)18);
        if (this.level.getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT)) {
            server.addFreshEntity(new ExperienceOrb(server, this.sculkCentipede.getX(), this.sculkCentipede.getY(), this.sculkCentipede.getZ(), 1 + this.sculkCentipede.getRandom().nextInt(7) + 1));
        }
    }
}


