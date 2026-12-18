package com.berlium.deeperdarker_ex.content.data;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.kyanite.deeperdarker.util.DDTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.TrapezoidFloat;
import net.minecraft.util.valueproviders.UniformFloat;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.carver.CarverDebugSettings;
import net.minecraft.world.level.levelgen.carver.CanyonCarverConfiguration;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;

public class EXCarverProvider {
    public static final ResourceKey<ConfiguredWorldCarver<?>> OTHERSIDE_CANYONS = registerKey("ravine");
    private static ResourceKey<ConfiguredWorldCarver<?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_CARVER, ResourceLocation.fromNamespaceAndPath(DeeperDarkerEX.MODID, name));
    }

    public static void bootstrap(BootstapContext<ConfiguredWorldCarver<?>> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        context.register(OTHERSIDE_CANYONS, WorldCarver.CANYON.configured(new CanyonCarverConfiguration(
                0.3f,
                UniformHeight.of(VerticalAnchor.aboveBottom(15), VerticalAnchor.belowTop(15)),
                ConstantFloat.of(4.0f),
                VerticalAnchor.aboveBottom(10),
                CarverDebugSettings.of(
                        false,
                        Blocks.WARPED_BUTTON.defaultBlockState()
                                .setValue(BlockStateProperties.ATTACH_FACE, AttachFace.WALL)
                                .setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH)
                                .setValue(BlockStateProperties.POWERED, false),
                        Blocks.CANDLE.defaultBlockState(),
                        Blocks.ORANGE_STAINED_GLASS.defaultBlockState(),
                        Blocks.GLASS.defaultBlockState()
                ),
                blocks.getOrThrow(DDTags.Blocks.OTHERSIDE_CARVER_REPLACEABLES),
                UniformFloat.of(-0.125f, 0.2f),
                new CanyonCarverConfiguration.CanyonShapeConfiguration(
                        UniformFloat.of(0.8f, 5.5f),
                        TrapezoidFloat.of(0.0f, 6.0f, 2.0f),
                        6,
                        UniformFloat.of(0.4f, 1.0f),
                        1.0f,
                        0.0f
                )
        )));
    }

}
