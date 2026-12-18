package com.berlium.deeperdarker_ex;

import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.berlium.deeperdarker_ex.content.EXEntities;
import com.berlium.deeperdarker_ex.content.EXItems;
import com.berlium.deeperdarker_ex.content.EXCreativeTabs;
import com.berlium.deeperdarker_ex.content.data.EXBiomeModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(DeeperDarkerEX.MODID)
public class DeeperDarkerEX
{
    public static final String MODID = "deeperdarker_ex";
    @SuppressWarnings("removal")
    public DeeperDarkerEX() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        EXItems.ITEMS.register(eventBus);
        EXBlocks.BLOCKS.register(FMLJavaModLoadingContext.get().getModEventBus());
        EXEntities.ENTITIES.register(eventBus);
        EXBiomeModifier.BIOME_MODIFIER_SERIALIZERS.register(eventBus);
        // I'm shoving my items to Deeper & Darker's tab to prevent tab inflation
        eventBus.addListener(EXCreativeTabs::buildCreativeTab);
    };
}
