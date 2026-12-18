package com.berlium.deeperdarker_ex.mixins;

import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import com.kyanite.deeperdarker.content.entities.SculkSnapper;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class BabyRendererMixin extends EntityRenderer<LivingEntity> {
    protected BabyRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    // It Works When You INJECT????
    @Inject(method = "scale", at = @At("HEAD"))
    private void deeperdarker_ex$scaleBaby(LivingEntity entity, PoseStack poseStack, float partialTick, CallbackInfo ci) {
        if (entity instanceof SculkCentipede centipede && centipede.isBaby()) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
        if (entity instanceof SculkSnapper snapper && snapper.isBaby()) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
        }
    }
}