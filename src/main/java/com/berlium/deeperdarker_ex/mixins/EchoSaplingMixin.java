package com.berlium.deeperdarker_ex.mixins;

import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.kyanite.deeperdarker.content.DDBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BushBlock.class)
public abstract class EchoSaplingMixin {
    @Inject(method = "canSurvive", at = @At("HEAD"), cancellable = true)
    private void deeperdarker_ex$canSurvive(BlockState blockState, LevelReader levelReader, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        if (deeperdarker_ex$isEchoSapling(this) && levelReader.getBlockState(blockPos.below()).is(EXBlocks.ECHO_SCULK_STONE.get())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mayPlaceOn", at = @At("HEAD"), cancellable = true)
    private void deeperdarker_ex$mayPlaceOn(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        if (deeperdarker_ex$isEchoSapling(this) && blockState.is(EXBlocks.ECHO_SCULK_STONE.get())) {
            cir.setReturnValue(true);
        }
    }

    @Unique
    private static boolean deeperdarker_ex$isEchoSapling(Object block) {
        return block == DDBlocks.ECHO_SAPLING.get();
    }
}