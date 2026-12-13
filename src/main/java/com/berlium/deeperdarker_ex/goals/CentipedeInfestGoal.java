package com.berlium.deeperdarker_ex.goals;


import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.LevelReader;

public class CentipedeInfestGoal extends MoveToBlockGoal {

    public CentipedeInfestGoal(PathfinderMob p_25609_, double p_25610_, int p_25611_) {
        super(p_25609_, p_25610_, p_25611_);
    }

    @Override
    protected boolean isValidTarget(LevelReader p_25619_, BlockPos p_25620_) {
        return false;
    }

    public void tick() {
        super.tick();
        // Infests The Block
        if (this.isReachedTarget()) {
        } else {
            // Attack the Player/Causer Of Breeding if they caused it???
            // Use Villager Pissed Off
        }
        }

    }
