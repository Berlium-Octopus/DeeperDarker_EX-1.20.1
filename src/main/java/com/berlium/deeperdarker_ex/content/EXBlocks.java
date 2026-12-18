package com.berlium.deeperdarker_ex.content;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.berlium.deeperdarker_ex.content.block.CageFlowerBlock;
import com.berlium.deeperdarker_ex.content.block.EchoSculkStoneBlock;
import com.berlium.deeperdarker_ex.content.block.InfestedGrimeBlock;
import com.berlium.deeperdarker_ex.content.block.SpiroGrassBlock;
import com.kyanite.deeperdarker.content.DDBlocks;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.function.Supplier;

public class EXBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, DeeperDarkerEX.MODID);
    public static final RegistryObject<Block> INFESTED_GRIME = register("infested_sculk_grime", () -> new InfestedGrimeBlock(BlockBehaviour.Properties.copy(Blocks.SCULK).strength(0.6f).mapColor(MapColor.COLOR_CYAN)));
    public static final RegistryObject<Block> ECHO_SCULK_STONE = register("echo_sculk_stone", () -> new EchoSculkStoneBlock(BlockBehaviour.Properties.copy(DDBlocks.SCULK_STONE.get()).strength(1.5f, 4f).mapColor(MapColor.COLOR_PURPLE)));
    public static final RegistryObject<Block> CAGE_FLOWER = register("cage_flower", () -> new CageFlowerBlock(() -> MobEffects.DAMAGE_RESISTANCE, 16, BlockBehaviour.Properties.of().lightLevel(state -> 16).noCollission().instabreak().sound(SoundType.GRASS).mapColor(MapColor.PLANT).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> SPIROGRASS = register("spirograss", () -> new SpiroGrassBlock(BlockBehaviour.Properties.copy(Blocks.GRASS).lightLevel(state -> 1).mapColor(MapColor.COLOR_GRAY)));

    private static <T extends Block> RegistryObject<T> register(String name, Supplier<T> block) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        EXItems.ITEMS.register(name, () -> new BlockItem(registeredBlock.get(), new Item.Properties()));
        return registeredBlock;
    }
}