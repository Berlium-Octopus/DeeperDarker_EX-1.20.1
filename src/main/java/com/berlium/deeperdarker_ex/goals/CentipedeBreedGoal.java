package com.berlium.deeperdarker_ex.goals;

import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import java.util.EnumSet;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;


public class CentipedeBreedGoal extends Goal {
    private static final TargetingConditions PARTNER_TARGETING = TargetingConditions.forNonCombat().range(8.0).ignoreLineOfSight();
    private final SculkCentipede sculkCentipede;
    protected final Level level;
    @Nullable
    protected Animal partner;
    private int loveTime;
    private final double speedModifier;


    public CentipedeBreedGoal(SculkCentipede sculkCentipede1, SculkCentipede sculkCentipede, double d) {
        this.sculkCentipede = sculkCentipede1;
        this.level = sculkCentipede.level();
        this.speedModifier = d;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!this.sculkCentipede.isInLove()) {
            return false;
        }

        this.partner = this.getFreePartner();
        return this.partner != null;
    }

    @Override
    public boolean canContinueToUse() {
        return this.partner.isAlive() && this.partner.isInLove() && this.loveTime < 60;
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

    @Nullable
    private SculkCentipede getFreePartner() {
        List<? extends SculkCentipede> list = this.level.getNearbyEntities(PARTNER_TARGETING, this.sculkCentipede, this.sculkCentipede.getBoundingBox().inflate(8.0));
        double d = Double.MAX_VALUE;
        Animal animal = null;

        for (SculkCentipede sculkCentipede2 : list) {
            if (this.sculkCentipede.canMate(sculkCentipede2) && this.sculkCentipede.distanceToSqr(sculkCentipede2) < d) {
                sculkCentipede = sculkCentipede2;
                d = this.sculkCentipede.distanceToSqr(sculkCentipede2);
            }
        }

        return sculkCentipede;
    }

    protected void breed() {
        // Add Scyned Data simmilar to setHasEgg
        // Do the XP Thing
        // REFS
        // https://github.com/AlexModGuy/AlexsCaves/blob/main/src/main/java/com/github/alexmodguy/alexscaves/server/entity/ai/AnimalBreedEggsGoal.java
        // https://github.com/LeoMinecraftModding/eternal-starlight/blob/e5e69ccb113b574b7a5200fb3ad6bfdc3ac09d45/common/src/main/java/cn/leolezury/eternalstarlight/common/entity/living/monster/Stranghoul.java#L530
        this.sculkCentipede.spawnChildFromBreeding((ServerLevel)this.level, this.partner);
    }
}

