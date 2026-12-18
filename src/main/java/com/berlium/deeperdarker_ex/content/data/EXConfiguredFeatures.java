package com.berlium.deeperdarker_ex.content.data;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.util.DDTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.VegetationPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class EXConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> INFESTED_GRIME_PATCHES = registerKey("grime_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ECHO_STONE_PATCH = registerKey("echoing_forest_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ECHO_SOIL_PATCH = registerKey("echoing_soil_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ECHO_FOREST_VEGETATION = registerKey("echoing_forest_vegetation");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOMING_MOSS_PATCH = registerKey("blooming_moss_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DEEPLAND_VEGETATION = registerKey("deepland_sculk_vegetation");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DEEPLAND_SCULK_PATCH = registerKey("deepland_sculk_patch");
    // I Need To Remake It bcs this breaks the runData
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOMING_MOSS_VEGETATION = registerKey("blooming_moss_vegetation");


    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        BlockStateProvider soilStates = new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(EXBlocks.ECHO_SCULK_STONE.get().defaultBlockState(), 5).add(DDBlocks.ECHO_SOIL.get().defaultBlockState(), 1).build());
        BlockStateProvider grimeStates = new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(EXBlocks.INFESTED_GRIME.get().defaultBlockState(), 4).add(DDBlocks.SCULK_GRIME.get().defaultBlockState(), 6).build());
        register(context, INFESTED_GRIME_PATCHES, Feature.VEGETATION_PATCH, new VegetationPatchConfiguration(DDTags.Blocks.SCULK_STONE_REPLACEABLES, grimeStates, PlacementUtils.inlinePlaced(Feature.NO_OP, NoneFeatureConfiguration.INSTANCE), CaveSurface.FLOOR, ConstantInt.of(1), 0, 1, 0.3f, UniformInt.of(0, 1), 0.4f));
        // ADD FEATURES NOW NOW NOW DONT FORGET
        register(context, DEEPLAND_VEGETATION, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(DDBlocks.SCULK_TENDRILS.get().defaultBlockState(), 3).add(DDBlocks.SCULK_VINES.get().defaultBlockState(), 3))));
        register(context, ECHO_FOREST_VEGETATION, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(EXBlocks.CAGE_FLOWER.get().defaultBlockState(), 3).add(EXBlocks.SPIROGRASS.get().defaultBlockState(), 5))));
        register(context, BLOOMING_MOSS_VEGETATION, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(DDBlocks.GLOWING_FLOWERS.get().defaultBlockState(), 1).add(DDBlocks.GLOWING_GRASS.get().defaultBlockState(), 1))));
        register(context, ECHO_STONE_PATCH, Feature.VEGETATION_PATCH, new VegetationPatchConfiguration(DDTags.Blocks.GLOOMY_SCULK_REPLACEABLE, soilStates, PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ECHO_FOREST_VEGETATION)), CaveSurface.FLOOR, ConstantInt.of(1), 0, 2, 0.08f, UniformInt.of(1, 2), 0.5f));
        register(context, ECHO_SOIL_PATCH, Feature.VEGETATION_PATCH, new VegetationPatchConfiguration(DDTags.Blocks.GLOOMY_SCULK_REPLACEABLE, SimpleStateProvider.simple(DDBlocks.ECHO_SOIL.get().defaultBlockState()), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(ECHO_FOREST_VEGETATION)), CaveSurface.FLOOR, ConstantInt.of(1), 0, 2, 0.08f, UniformInt.of(1, 2), 0.5f));
        register(context, BLOOMING_MOSS_PATCH, Feature.VEGETATION_PATCH, new VegetationPatchConfiguration(DDTags.Blocks.GLOOMY_SCULK_REPLACEABLE, SimpleStateProvider.simple(DDBlocks.BLOOMING_MOSS_BLOCK.get().defaultBlockState()), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(BLOOMING_MOSS_VEGETATION)), CaveSurface.FLOOR, ConstantInt.of(1), 0, 2, 0.08f, UniformInt.of(1, 2), 0.5f));
        register(context, DEEPLAND_SCULK_PATCH, Feature.VEGETATION_PATCH, new VegetationPatchConfiguration(DDTags.Blocks.GLOOMY_SCULK_REPLACEABLE, SimpleStateProvider.simple(Blocks.SCULK.defaultBlockState()), PlacementUtils.inlinePlaced(configuredFeatures.getOrThrow(DEEPLAND_VEGETATION)), CaveSurface.FLOOR, ConstantInt.of(1), 0, 2, 0.21f, UniformInt.of(1, 2), 0.5f));



    }
    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(DeeperDarkerEX.MODID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}