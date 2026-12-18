package com.berlium.deeperdarker_ex.server.goals;

import com.berlium.deeperdarker_ex.content.EXItems;
import com.berlium.deeperdarker_ex.util.CentipedeHelper;
import com.berlium.deeperdarker_ex.util.InfestedGrimeGrower;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import com.kyanite.deeperdarker.util.DDTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;

public class CentipedeInfestGoal extends MoveToBlockGoal {
// I don't know why but sometimes the centipede is very stupid
    private final SculkCentipede sculkCentipede;
    private int layEggCounter;

    public CentipedeInfestGoal(PathfinderMob sculkCentipede, double d) {
        super(sculkCentipede, d, 16, 4);
        this.sculkCentipede = (SculkCentipede) sculkCentipede;
    }

    @Override
    public boolean canUse() {
        if (!((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$hasEgg()) {
            return false;
        }
        boolean searchingForTarget = this.nextStartTick <= 0;
        if (super.canUse()) {
            return true;
        }
        if (searchingForTarget) {
            this.failInfestation();
        }
        return false;
    }


    @Override
    public boolean canContinueToUse() {
        if (!((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$hasEgg()) {
            return false;
        }
        if (super.canContinueToUse()) {
            return true;
        }
        this.failInfestation();
        return false;
    }

    @Override
    protected boolean isValidTarget(LevelReader levelReader, BlockPos blockPos) {
        // HMM STRIDERS SAVE ME NOW
        return levelReader.getBlockState(blockPos).is(DDTags.Blocks.SCULK_STONE_REPLACEABLES) && levelReader.getBlockState(blockPos.above()).isAir();
    }
    public void start() {
        super.start();
        layEggCounter = 0;
    }

    @Override
    public void tick() {
        super.tick();
        BlockPos blockpos = this.blockPos.above();
        ServerLevel level = (ServerLevel) this.sculkCentipede.level();

        if (!this.isReachedTarget()) {
            this.layEggCounter = 0;
            return;
        }
        if (++this.layEggCounter < 1200) {
            return;
        }

        boolean infestationGrower = new InfestedGrimeGrower().growTree(level, level.getChunkSource().getGenerator(), blockpos, level.getBlockState(blockpos), level.random);
        if (infestationGrower) {
            level.gameEvent(GameEvent.BLOCK_PLACE, blockpos, GameEvent.Context.of(this.sculkCentipede, level.getBlockState(blockpos)));
            ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$setHasEgg(false);
            // NOTE TO SELF DONT BE TEMPTED TO DELETE THE PLAYER SOMEHOW IT FIXES MY ISSUES????
            level.playSound((Player)null, blockpos, SoundEvents.TURTLE_LAY_EGG, SoundSource.BLOCKS, 1.0F, 0.8F);
            level.broadcastEntityEvent(this.sculkCentipede, (byte) 18);
        } else {
            this.failInfestation();
        }
    }
    // If Breeding Fails Beat Up The Breeder #Beastmode
    // Uses Villager Pissed Off Particles
    private void failInfestation() {
        if (!((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$hasEgg()) return;
        ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$setHasEgg(false);
        ServerLevel level = (ServerLevel) this.sculkCentipede.level();
        this.sculkCentipede.spawnAtLocation(new ItemStack(EXItems.SLIGHT_EPITOKE.get(), level.random.nextInt(1, 3)));
        level.broadcastEntityEvent(this.sculkCentipede, (byte) 13);
        level.playSound((Player)null, this.sculkCentipede.blockPosition(), SoundEvents.SOUL_ESCAPE, SoundSource.BLOCKS, 1.0F, 0.8F);
        ((CentipedeHelper) this.sculkCentipede).deeperdarker_ex$beatUpBreeder();
    }
};
