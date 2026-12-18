package com.berlium.deeperdarker_ex.content.data.loot;

import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.kyanite.deeperdarker.content.DDBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class EXBlockLootModifier extends BlockLootSubProvider {
    public EXBlockLootModifier() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(EXBlocks.CAGE_FLOWER.get());
        this.dropSelf(EXBlocks.SPIROGRASS.get());
        this.add(EXBlocks.ECHO_SCULK_STONE.get(), createSilkTouchDispatchTable(EXBlocks.ECHO_SCULK_STONE.get(), LootItem.lootTableItem(DDBlocks.SCULK_STONE.get())));
        this.dropWhenSilkTouch(EXBlocks.INFESTED_GRIME.get());
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return EXBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}