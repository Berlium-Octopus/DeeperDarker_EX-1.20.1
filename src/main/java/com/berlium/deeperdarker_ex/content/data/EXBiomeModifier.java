package com.berlium.deeperdarker_ex.content.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EXBiomeModifier {
    public static final ResourceKey<BiomeModifier> ADD_ECHO_STONE_PATCH = registerKey("add_echo_stone_patch");
    public static final ResourceKey<BiomeModifier> ADD_RAVINE = registerKey("add_ravine");
    public static final DeferredRegister<Codec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS = DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, DeeperDarkerEX.MODID);
    private static final RegistryObject<Codec<AddCarversBiomeModifier>> ADD_CARVERS_BIOME_MODIFIER_TYPE = BIOME_MODIFIER_SERIALIZERS.register("add_carvers", () -> RecordCodecBuilder.create(instance -> instance.group(
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(AddCarversBiomeModifier::biomes),
            ConfiguredWorldCarver.LIST_CODEC.fieldOf("carvers").forGetter(AddCarversBiomeModifier::carvers),
            GenerationStep.Carving.CODEC.fieldOf("step").forGetter(AddCarversBiomeModifier::step)
    ).apply(instance, AddCarversBiomeModifier::new)));

    public static void bootstrap(BootstapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME).getOrThrow(EXBiomeTags.ECHOING_FOREST);
        var carvers = context.lookup(Registries.CONFIGURED_CARVER);

        context.register(ADD_ECHO_STONE_PATCH, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(biomes, HolderSet.direct(placedFeatures.getOrThrow(EXPlacedFeatures.ECHO_STONE_PATCH)), GenerationStep.Decoration.VEGETAL_DECORATION));
        context.register(ADD_RAVINE, new AddCarversBiomeModifier(biomes, HolderSet.direct(carvers.getOrThrow(EXCarverProvider.OTHERSIDE_CANYONS)), GenerationStep.Carving.AIR));
    }

    public record AddCarversBiomeModifier(HolderSet<Biome> biomes, HolderSet<ConfiguredWorldCarver<?>> carvers, GenerationStep.Carving step) implements BiomeModifier {
        @Override
        public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
            if (phase == Phase.ADD && biomes.contains(biome)) {
                carvers.forEach(carver -> builder.getGenerationSettings().getCarvers(step).add(carver));
            }
        }

        @Override
        public Codec<? extends BiomeModifier> codec() {
            return ADD_CARVERS_BIOME_MODIFIER_TYPE.get();
        }
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS,
                ResourceLocation.fromNamespaceAndPath(DeeperDarkerEX.MODID, name));
    }


}