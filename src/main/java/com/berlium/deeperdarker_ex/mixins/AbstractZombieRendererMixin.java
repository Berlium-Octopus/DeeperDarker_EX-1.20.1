package com.berlium.deeperdarker_ex.mixins;

import com.berlium.deeperdarker_ex.util.OthersideConversionHelper;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.world.entity.monster.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractZombieRenderer.class)
public abstract class AbstractZombieRendererMixin {

    @Inject(method = "isShaking(Lnet/minecraft/world/entity/monster/Zombie;)Z", at = @At("RETURN"), cancellable = true)
    private void deeperdarker_ex$shakeWhileConverting(Zombie zombie, CallbackInfoReturnable<Boolean> cir) {
        if (zombie instanceof OthersideConversionHelper convertingZombie && convertingZombie.deeperdarker_ex$isConverting()) {
            cir.setReturnValue(true);
        }
    }
}
