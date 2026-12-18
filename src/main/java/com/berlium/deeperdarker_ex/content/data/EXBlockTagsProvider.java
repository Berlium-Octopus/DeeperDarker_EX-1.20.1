package com.berlium.deeperdarker_ex.content.data;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.kyanite.deeperdarker.content.DDBlocks;
import com.kyanite.deeperdarker.util.DDTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class EXBlockTagsProvider extends BlockTagsProvider {
    public EXBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, DeeperDarkerEX.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_HOE).add(EXBlocks.INFESTED_GRIME.get(), EXBlocks.CAGE_FLOWER.get());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(EXBlocks.ECHO_SCULK_STONE.get());
        tag(BlockTags.SWORD_EFFICIENT).add(EXBlocks.CAGE_FLOWER.get(), EXBlocks.SPIROGRASS.get());

        tag(BlockTags.FLOWERS).add(EXBlocks.CAGE_FLOWER.get());
        tag(BlockTags.SMALL_FLOWERS).add(EXBlocks.CAGE_FLOWER.get());
        tag(Tags.Blocks.STONE).add(EXBlocks.ECHO_SCULK_STONE.get());

        tag(DDTags.Blocks.OTHERSIDE_CARVER_REPLACEABLES).add(EXBlocks.ECHO_SCULK_STONE.get());
        tag(DDTags.Blocks.SCULK_STONE_REPLACEABLES).add(EXBlocks.ECHO_SCULK_STONE.get());
        tag(DDTags.Blocks.SCULK_REPLACEABLES).add(EXBlocks.ECHO_SCULK_STONE.get());
        tag(DDTags.Blocks.GLOOMY_SCULK_REPLACEABLE).add(EXBlocks.ECHO_SCULK_STONE.get(), DDBlocks.BLOOMING_SCULK_STONE.get());
        tag(DDTags.Blocks.SCULK_VINE_PLACEABLE).add(EXBlocks.ECHO_SCULK_STONE.get());
        tag(DDTags.Blocks.GLOWING_VINE_PLACEABLE).add(EXBlocks.ECHO_SCULK_STONE.get());
    }
}
