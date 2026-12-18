package com.berlium.deeperdarker_ex.content;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.berlium.deeperdarker_ex.content.data.EXConfiguredFeatures;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.world.DDConfiguredFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


@Mod.EventBusSubscriber(modid = DeeperDarkerEX.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EXBonemealer {

    @SubscribeEvent
    public static void onBonemeal(BonemealEvent event) {
        Level level = event.getLevel();
        if (event.getEntity() == null) return;
        BlockPos blockPos = event.getPos();
        BlockState block = event.getBlock();
        boolean bloomingStone = block.is(DDBlocks.BLOOMING_SCULK_STONE.get());
        boolean bloomingMoss = block.is(DDBlocks.BLOOMING_MOSS_BLOCK.get());
        boolean echoSoil = block.is(DDBlocks.ECHO_SOIL.get());
        boolean sculk = block.is(Blocks.SCULK);

        if (!bloomingStone && !echoSoil && !bloomingMoss && !sculk) {
            return;
        }
        if (level.isClientSide) {
            event.setResult(Event.Result.ALLOW);
            return;
        }
        /*
        BlockState above = event.getLevel().getBlockState(blockPos.above());
        if (!above.isAir() && !above.canBeReplaced()) return;
        */
        boolean placed = false;
        if (bloomingMoss) {
            placed = level.registryAccess()
                    .registry(Registries.CONFIGURED_FEATURE)
                    .flatMap(registry -> registry.getHolder(EXConfiguredFeatures.BLOOMING_MOSS_PATCH))
                    .map(holder -> ((ConfiguredFeature<?, ?>) holder.value()).place(
                            (WorldGenLevel) level,
                            ((ServerLevel) level).getChunkSource().getGenerator(),
                            level.random,
                            blockPos.above()))
                    .orElse(false);
        } else if (bloomingStone) {
            placed = level.registryAccess()
                    .registry(Registries.CONFIGURED_FEATURE)
                    .flatMap(registry -> registry.getHolder(DDConfiguredFeatures.BLOOMING_SCULK_PATCH))
                    .map(holder -> ((ConfiguredFeature<?, ?>) holder.value()).place(
                            (WorldGenLevel) level,
                            ((ServerLevel) level).getChunkSource().getGenerator(),
                            level.random,
                            blockPos.above()))
                    .orElse(false);
        } else if (echoSoil) {
            placed = level.registryAccess()
                    .registry(Registries.CONFIGURED_FEATURE)
                    .flatMap(registry -> registry.getHolder(EXConfiguredFeatures.ECHO_SOIL_PATCH))
                    .map(holder -> ((ConfiguredFeature<?, ?>) holder.value()).place(
                            (WorldGenLevel) level,
                            ((ServerLevel) level).getChunkSource().getGenerator(),
                            level.random,
                            blockPos.above()))
                    .orElse(false);
        } else if (sculk){
            placed = level.registryAccess()
                    .registry(Registries.CONFIGURED_FEATURE)
                    .flatMap(registry -> registry.getHolder(EXConfiguredFeatures.DEEPLAND_SCULK_PATCH))
                    .map(holder -> ((ConfiguredFeature<?, ?>) holder.value()).place(
                            (WorldGenLevel) level,
                            ((ServerLevel) level).getChunkSource().getGenerator(),
                            level.random,
                            blockPos.above()))
                    .orElse(false);
        }
        event.setResult(placed ? Event.Result.ALLOW : Event.Result.DENY);
    }
}