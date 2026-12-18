package com.berlium.deeperdarker_ex.content.entity.projectile;

import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.berlium.deeperdarker_ex.content.EXEntities;
import com.berlium.deeperdarker_ex.content.EXItems;
import com.berlium.deeperdarker_ex.util.CentipedeHelper;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.content.DDEntities;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Set;

import static com.kyanite.deeperdarker.content.entities.DDMobType.SCULK;

public class ThrownEpitoke extends ThrowableItemProjectile {
    public ThrownEpitoke(EntityType<? extends ThrowableItemProjectile> p_37438_, LivingEntity p_37439_, Level p_37440_) {
        super(p_37438_, p_37439_, p_37440_);
    }

    public ThrownEpitoke(EntityType<? extends ThrownEpitoke> entityType, Level level) {
        super(entityType, level);
    }

    public ThrownEpitoke(Level level, LivingEntity livingEntity) {
        super(EXEntities.THROWNEPITOKE.get(), livingEntity, level);
    }
    @Override
    protected void onHit(@NotNull HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte) 3);
            this.discard();
        }
    }


    // Make the victim get aggroed and get dmg
    // No centipedes ok
    // Make it when hitting a block a chance of it getting infested
    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        // UHH IDK CHICKEN????? CHANCE!
        Entity theSicced = entityHitResult.getEntity();
        if (!this.level().isClientSide) {
            if (this.random.nextInt(4) == 0) {
                int i = this.random.nextInt(16) == 0 ? 4 : 1;
                if (theSicced instanceof LivingEntity victim) {
                    for (int j = 0; j < i; j++) {
                        SculkCentipede sculkCentipede = DDEntities.SCULK_CENTIPEDE.get().create(this.level());
                        if (sculkCentipede == null) continue;
                        ((CentipedeHelper) sculkCentipede).deeperdarker_ex$setAge(-24000);
                        sculkCentipede.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                        this.level().addFreshEntity(sculkCentipede);
                        // I think This Makes It Not Aggro??
                        if (theSicced instanceof Warden) return;
                        sculkCentipede.setTarget(victim);
                    }
                }
            }
            this.level().broadcastEntityEvent(this, (byte) 3);
            theSicced.hurt(this.damageSources().thrown(this, this.getOwner()), 1.5F);
        }
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult hit) {
        super.onHitBlock(hit);
        if (!(this.level() instanceof ServerLevel serverLevel)) return;

        BlockPos blockPos = hit.getBlockPos();
        BlockState result = this.degradeResult(serverLevel.getBlockState(blockPos));
        if (result == null) return;

        this.degrade(serverLevel, blockPos, result);
        // TODO MAKE THIS INTO CONFIG
        if (this.random.nextFloat() > 0.4F) {
            for (BlockPos near : BlockPos.betweenClosed(blockPos.offset(-1, -1, -1), blockPos.offset(1, 1, 1))) {
                if (near.equals(blockPos)) continue;
                if (near.distManhattan(blockPos) == 2) continue;
                BlockState nearResult = this.degradeResult(serverLevel.getBlockState(near));
                if (nearResult != null) this.degrade(serverLevel, near.immutable(), nearResult);
            }
        }
        serverLevel.playSound(null, blockPos, SoundEvents.SCULK_SHRIEKER_SHRIEK, SoundSource.BLOCKS, 0.3F, 1.3F + this.random.nextFloat() * 0.4F);
    }
    // TODO: MAYBE TURN THIS SET INTO A TAG IDK
    private static final Set<Block> SCULK_STONE_SET = Set.of(
            DDBlocks.SCULK_STONE.get(),
            DDBlocks.BLOOMING_SCULK_STONE.get(),
            EXBlocks.ECHO_SCULK_STONE.get()
    );

    @Nullable
    // TODO MAKE THIS INTO CONFIG
    private BlockState degradeResult(BlockState blockState) {
        if (blockState.is(DDBlocks.SCULK_GRIME.get()) && this.random.nextFloat() > 0.7F) {
            return EXBlocks.INFESTED_GRIME.get().defaultBlockState();
        }
        // TODO MAKE THIS INTO CONFIG
        if (SCULK_STONE_SET.contains(blockState.getBlock()) && this.random.nextFloat() > 0.4F) {
            return DDBlocks.SCULK_GRIME.get().defaultBlockState();
        }
        return null;
    }

    private void degrade(ServerLevel serverLevel, BlockPos blockPos, BlockState result) {
        serverLevel.setBlockAndUpdate(blockPos, result);
        serverLevel.sendParticles(ParticleTypes.SCULK_CHARGE_POP, this.getX(), this.getY(0.5), this.getZ(), 8, 0.25, 0.25, 0.25, 0.1);
        serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, result), blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5, 20, 0.3, 0.3, 0.3, 0.05);
        serverLevel.playSound(null, blockPos, SoundEvents.SCULK_BLOCK_BREAK, SoundSource.BLOCKS, 1.6F, 0.8F + this.random.nextFloat() * 0.4F);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            for (int i = 0; i < 4; i++) {
                this.level().addParticle(ParticleTypes.SCULK_SOUL,
                        this.getX() + (this.random.nextDouble() - 0.5) * 0.4,
                        this.getY() + (this.random.nextDouble() - 0.5) * 0.4,
                        this.getZ() + (this.random.nextDouble() - 0.5) * 0.4,
                        0, 0.02, 0);
            }
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    protected @NotNull Item getDefaultItem() {
        return EXItems.SLIGHT_EPITOKE.get();
    }

}
