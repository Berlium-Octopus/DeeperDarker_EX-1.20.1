package com.berlium.deeperdarker_ex.content.block;

import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.content.DDEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import java.util.function.Supplier;

import static com.kyanite.deeperdarker.content.DDBlocks.ECHO_SOIL;

@SuppressWarnings("deprecation, NullableProblems")
public class CageFlowerBlock extends FlowerBlock {

    public CageFlowerBlock(Supplier<MobEffect> effectSupplier, int seconds, Properties properties) {
        super(effectSupplier, seconds, properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return blockState.is(DDBlocks.SCULK_STONE.get()) || blockState.is(EXBlocks.ECHO_SCULK_STONE.get()) || blockState.is(ECHO_SOIL.get()) || super.mayPlaceOn(blockState, blockGetter, blockPos);
    }

    public void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        if (!level.isClientSide) {
            if (entity instanceof LivingEntity livingEntity) {
                livingEntity.addEffect(new MobEffectInstance(DDEffects.SCULK_AFFINITY.get(), 40));
            }
        }
    }

}