package com.berlium.deeperdarker_ex.mixins;

import com.berlium.deeperdarker_ex.util.OthersideConversionHelper;
import com.kyanite.deeperdarker.DeeperDarker;
import com.kyanite.deeperdarker.content.DDEntities;
import com.kyanite.deeperdarker.content.entities.Shattered;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;

@Mixin(Zombie.class)
public abstract class ZombieMixin extends Monster implements OthersideConversionHelper {

    @Shadow
    public abstract boolean isUnderWaterConverting();

    @Unique
    protected int deeperdarker_ex$timeInOtherside;

    @Unique
    // DONT CHANGE THIS OK
    private static final EntityDataAccessor<Boolean> DATA_IMMUNE_TO_SHATTERING = SynchedEntityData.defineId(Zombie.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final ResourceKey<Level> deeperdarker_ex$OTHERSIDE = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(DeeperDarker.MOD_ID,"otherside"));

    protected ZombieMixin(EntityType<? extends Monster> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
    }

    @Unique
    public void deeperdarker_ex$setImmuneToShattering(boolean bl) {
        this.getEntityData().set(DATA_IMMUNE_TO_SHATTERING, bl);
    }

    @Unique
    protected boolean deeperdarker_ex$isImmuneToShattering() {
        return this.getEntityData().get(DATA_IMMUNE_TO_SHATTERING);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void deeperdarker_ex$defineSynchedData(CallbackInfo ci) {
        this.entityData.define(DATA_IMMUNE_TO_SHATTERING, false);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void deeperdarker_ex$addAdditionalSaveData(CompoundTag p_34319_, CallbackInfo ci) {
        if (this.deeperdarker_ex$isImmuneToShattering()) {
            p_34319_.putBoolean("IsImmuneToShattering", true);
        }

        p_34319_.putInt("TimeInOtherside", this.deeperdarker_ex$timeInOtherside);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void deeperdarker_ex$readAdditionalSaveData(CompoundTag p_34319_, CallbackInfo ci) {
        this.deeperdarker_ex$setImmuneToShattering(p_34319_.getBoolean("IsImmuneToShattering"));
        this.deeperdarker_ex$timeInOtherside = p_34319_.getInt("TimeInOtherside");
    }

    @Unique
    protected void deeperdarker_ex$finishConversion(ServerLevel serverLevel) {
        Shattered shattered = this.convertTo(DDEntities.SHATTERED.get(), true);
        if (shattered != null) {
            shattered.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0));
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    protected void tick(CallbackInfo ci) {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (!this.isAlive() && this.isNoAi()) {
            return;
        }
        // NO CONVERSION IF CONVERTING???
        if (this.deeperdarker_ex$isConverting() && !this.isUnderWaterConverting()) {
            this.deeperdarker_ex$timeInOtherside++;
        } else {
            this.deeperdarker_ex$timeInOtherside = 0;
        }
        if (this.deeperdarker_ex$timeInOtherside > 600) {
            this.playSound(SoundEvents.ZOMBIE_INFECT);
            this.playSound(SoundEvents.SCULK_BLOCK_SPREAD);
            this.deeperdarker_ex$finishConversion(serverLevel);
        }
    }

    @Unique
    public boolean deeperdarker_ex$isConverting() {
        return (this.getType() != EntityType.ZOMBIFIED_PIGLIN) && this.level().dimension().equals(deeperdarker_ex$OTHERSIDE) && !this.deeperdarker_ex$isImmuneToShattering() && !this.isNoAi();
    }

}
