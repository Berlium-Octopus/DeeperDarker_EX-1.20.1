package com.berlium.deeperdarker_ex.util;

import com.berlium.deeperdarker_ex.content.data.EXConfiguredFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class InfestedGrimeGrower extends AbstractTreeGrower {
    @Override
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean bl) {
        return EXConfiguredFeatures.INFESTED_GRIME_PATCHES;
    }
}