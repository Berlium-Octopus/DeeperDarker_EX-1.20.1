package com.berlium.deeperdarker_ex.content.data;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class EXBiomeTags {
    public static final TagKey<Biome> ECHOING_FOREST = TagKey.create(Registries.BIOME,
            ResourceLocation.fromNamespaceAndPath(DeeperDarkerEX.MODID, "echoing_forest"));
}