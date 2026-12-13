package com.berlium.deeperdarker_ex;

import com.berlium.deeperdarker_ex.content.EXItems;
import com.berlium.deeperdarker_ex.util.EXCreativeTabs;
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
        EXCreativeTabs.CREATIVE_MODE_TABS.register(eventBus);
    };
}
