package com.berlium.deeperdarker_ex.mixins;


import com.berlium.deeperdarker_ex.server.goals.CentipedeBreedGoal;
import com.berlium.deeperdarker_ex.server.goals.CentipedeInfestGoal;
import com.berlium.deeperdarker_ex.util.CentipedeHelper;
import com.kyanite.deeperdarker.content.DDItems;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import com.kyanite.deeperdarker.content.entities.SculkSnapper;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.network.syncher.SynchedEntityData;

import javax.annotation.Nullable;
import java.util.UUID;

@Mixin(SculkCentipede.class)
public abstract class SculkCentipedeMixin extends Monster implements CentipedeHelper {

    @Unique
    private int deeperdarker_ex$inLove;

    @Unique
    private UUID deeperdarker_ex$loveCause;

    @Unique
    protected int deeperdarker_ex$age;

    @Unique
    public int deeperdarker_ex$getAge() {
        return this.deeperdarker_ex$age;
    }

    @Unique
    public boolean deeperdarker_ex$isInLove() {
        return this.deeperdarker_ex$inLove > 0;
    }

    @Unique
    // Note To Self Don't Change The Class
    private static final EntityDataAccessor<Boolean> deeperdarker_ex$BABY = SynchedEntityData.defineId(SculkCentipede.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> deeperdarker_ex$HAS_EGG = SynchedEntityData.defineId(SculkCentipede.class, EntityDataSerializers.BOOLEAN);


    @Unique
    public boolean deeperdarker_ex$hasEgg() {
        return this.entityData.get(deeperdarker_ex$HAS_EGG);
    }

    @Unique
    // 1.0.5 TODO - Make Em Have Eggs IN Thy Model
    public void deeperdarker_ex$setHasEgg(boolean bl) {
        this.entityData.set(deeperdarker_ex$HAS_EGG, bl);
    }


    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(deeperdarker_ex$BABY, false);
        this.entityData.define(deeperdarker_ex$HAS_EGG, false);
    }

    @Override
    public boolean isBaby() {
        return this.entityData.get(deeperdarker_ex$BABY);
    }

    @Unique
    public void deeperdarker_ex$setAge(int age) {
        this.deeperdarker_ex$age = age;
        this.entityData.set(deeperdarker_ex$BABY, age < 0);
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (deeperdarker_ex$BABY.equals(key)) this.refreshDimensions();
    }

    @Unique
    public void deeperdarker_ex$setInLove(@Nullable Player player) {
        this.deeperdarker_ex$inLove = 600;
        if (player != null) {
            this.deeperdarker_ex$loveCause = player.getUUID();
        }

        this.level().broadcastEntityEvent(this, (byte)18);
    }

    @Override
    public SpawnGroupData finalizeSpawn(
            @NotNull ServerLevelAccessor serverLevelAccessor,
            @NotNull DifficultyInstance difficultyInstance,
            @NotNull MobSpawnType mobSpawnType,
            @Nullable SpawnGroupData spawnGroupData,
            @Nullable CompoundTag compoundTag) {

        if (this.random.nextFloat() < 0.15F) {
            this.deeperdarker_ex$setAge(-24000);
        }
        return super.finalizeSpawn(serverLevelAccessor, difficultyInstance, mobSpawnType, spawnGroupData, compoundTag);
    }

    @Unique
    @Nullable
    public ServerPlayer deeperdarker_ex$getLoveCause() {
        if (this.deeperdarker_ex$loveCause == null) {
            return null;
        }

        Player player = this.level().getPlayerByUUID(this.deeperdarker_ex$loveCause);
        return player instanceof ServerPlayer ? (ServerPlayer)player : null;
    }

    @Unique
    public void deeperdarker_ex$setLoveCause(ServerPlayer player) {
        this.deeperdarker_ex$loveCause = player.getUUID();
    }

    @Unique
    public void deeperdarker_ex$beatUpBreeder() {
        ServerPlayer player = this.deeperdarker_ex$getLoveCause();
        if (player != null && player.isAlive() && !player.isCreative() && !player.isSpectator()) {
            this.setTarget(player);
        }
    }

    @Unique
    public void deeperdarker_ex$resetLove() {
        this.deeperdarker_ex$inLove = 0;
    }

    @Unique
    public boolean deeperdarker_ex$canMate(SculkCentipede sculkcentipede) {
        SculkCentipede self = (SculkCentipede) (Object) this;
        CentipedeHelper partner = (CentipedeHelper) sculkcentipede;
        if (sculkcentipede == self) {
            return false;
        }
        return this.deeperdarker_ex$isInLove() && !this.deeperdarker_ex$hasEgg() && this.deeperdarker_ex$getAge() == 0
                && partner.deeperdarker_ex$isInLove() && !partner.deeperdarker_ex$hasEgg() && partner.deeperdarker_ex$getAge() == 0;
    }


    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        compoundTag.putInt("InLove", this.deeperdarker_ex$inLove);
        if (this.deeperdarker_ex$loveCause != null) {
            compoundTag.putUUID("LoveCause", this.deeperdarker_ex$loveCause);
        }
        compoundTag.putBoolean("HasEgg", this.deeperdarker_ex$hasEgg());
        compoundTag.putInt("Age", this.deeperdarker_ex$age);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        this.deeperdarker_ex$setHasEgg(compoundTag.getBoolean("HasEgg"));
        this.deeperdarker_ex$inLove = compoundTag.getInt("InLove");
        this.deeperdarker_ex$loveCause = compoundTag.hasUUID("LoveCause") ? compoundTag.getUUID("LoveCause") : null;
        this.deeperdarker_ex$setAge(compoundTag.getInt("Age"));
    }


    @Inject(method = "registerGoals", at = @At("HEAD"))
    protected void deeperdarker_ex$registerGoals(CallbackInfo ci) {
        this.goalSelector.addGoal(1, new CentipedeInfestGoal(this, 2));
        // When Breeding Fails Use The CentipedeBreedGoal To set aggro to the breeder??????????????????
        // Yes
        this.goalSelector.addGoal(2, new CentipedeBreedGoal(this, 0.8, 1.5));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.1, Ingredient.of(DDItems.SOUL_DUST.get()), false));
        // The Centipedes are the natural predators of the snappers
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, SculkSnapper.class, true));
    }



    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        if (itemStack.is(DDItems.SOUL_DUST.get())) {
            int i = this.deeperdarker_ex$getAge();
            if (!this.level().isClientSide && i == 0 && this.deeperdarker_ex$canFallInLove()) {
                this.deeperdarker_ex$usePlayerItem(player, interactionHand, itemStack);
                this.deeperdarker_ex$setInLove(player);
                return InteractionResult.SUCCESS;
            }
            // IM NOT ADDING FORCEDAGE DEAL WITH IT
            // There is a bug where players can't really fully make it age due to the division snail greek myth thinggy
            // TODO 1.0.1 Cap Baby Age
            if (this.isBaby()) {
                this.deeperdarker_ex$usePlayerItem(player, interactionHand, itemStack);
                if (!this.level().isClientSide) {
                    this.deeperdarker_ex$setAge(i - (i / 20));
                }
                for (i = 0; i < 7; i++) {
                    double d = this.getRandom().nextGaussian() * 0.02;
                    double e = this.getRandom().nextGaussian() * 0.02;
                    double f = this.getRandom().nextGaussian() * 0.02;
                    this.level().addParticle(ParticleTypes.HAPPY_VILLAGER, this.getRandomX(1.0), this.getRandomY() + 0.5, this.getRandomZ(1.0), 0.0, 0.0, 0.0);
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }

            if (this.level().isClientSide) {
                return InteractionResult.CONSUME;
            }
        }
        return super.mobInteract(player, interactionHand);
    }

    @Unique
    protected void deeperdarker_ex$usePlayerItem(Player player, InteractionHand interactionHand, ItemStack itemStack) {
        if (!player.getAbilities().instabuild) {
            itemStack.shrink(1);
        }
    }

    @Unique
    public boolean deeperdarker_ex$canFallInLove() {
        return this.deeperdarker_ex$inLove <= 0  && !this.deeperdarker_ex$hasEgg();
    }

    @Override
    public boolean hurt(@NotNull DamageSource damageSource, float f) {
        if (this.isInvulnerableTo(damageSource)) {
            return false;
        }

        this.deeperdarker_ex$inLove = 0;
        return super.hurt(damageSource, f);
    }

    @Inject(method = "handleEntityEvent", at = @At("HEAD"), cancellable = true)
    private void deeperdarker_ex$centipedeparticles(byte b, CallbackInfo ci) {
        if (b != 18 && b != 13) return;
        if (b == 18) {
            for (int i = 0; i < 7; i++) {
                double d = this.getRandom().nextGaussian() * 0.02;
                double e = this.getRandom().nextGaussian() * 0.02;
                double f = this.getRandom().nextGaussian() * 0.02;
                this.level().addParticle(ParticleTypes.HEART, this.getRandomX(1.0), this.getRandomY() + 0.5, this.getRandomZ(1.0), d, e, f);
            }
        } else {
            for (int i = 0; i < 7; i++) {
                double d = this.getRandom().nextGaussian() * 0.02;
                double e = this.getRandom().nextGaussian() * 0.02;
                double f = this.getRandom().nextGaussian() * 0.02;
                this.level().addParticle(ParticleTypes.ANGRY_VILLAGER, this.getRandomX(1.0), this.getRandomY() + 0.5, this.getRandomZ(1.0), d, e, f);
            }
        }
        ci.cancel();
    }


    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide) {
            int age = this.deeperdarker_ex$age;
            if (age != 0) this.deeperdarker_ex$setAge(age < 0 ? age + 1 : age - 1);
        }
        if (this.deeperdarker_ex$hasEgg() && this.tickCount % 10 == 0) {
            for (int i = 0; i < 7; i++) {
                double d = this.random.nextGaussian() * 0.02;
                double e = this.random.nextGaussian() * 0.02;
                double f = this.random.nextGaussian() * 0.02;
                if (this.level() instanceof ServerLevel server) {
                    server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, server.getBlockState(this.blockPosition().below())), this.getX(), this.getY() - 0.1, this.getZ(), 6, 0.3, 0.05, 0.3, 0.1);
                    server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY() + 0.8, this.getZ(), 1, 0.4, 0.2, 0.4, 0.0);
                }
            }
            if (this.random.nextFloat() < 0.6F && this.level() instanceof ServerLevel server) {
                server.playSound(null, this.blockPosition(), SoundEvents.ROOTED_DIRT_BREAK, SoundSource.BLOCKS, 0.7F, 0.8F + this.random.nextFloat() * 0.3F);
            }
        }
        if (this.deeperdarker_ex$getAge() != 0) {
            this.deeperdarker_ex$inLove = 0;
        }
        if (this.deeperdarker_ex$inLove > 0) {
            this.deeperdarker_ex$inLove--;
            if (this.deeperdarker_ex$inLove % 10 == 0) {
                double d = this.random.nextGaussian() * 0.02;
                double e = this.random.nextGaussian() * 0.02;
                double f = this.random.nextGaussian() * 0.02;
                if (this.level() instanceof ServerLevel server) {
                    server.sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + 0.8, this.getZ(), 1, 0.4, 0.2, 0.4, 0.0);
                }
            }
        }
    }


    protected SculkCentipedeMixin(EntityType<? extends Monster> p_33002_, Level p_33003_, int inLove, UUID loveCause) {
        super(p_33002_, p_33003_);
        this.deeperdarker_ex$inLove = inLove;
    }
}