package com.berlium.deeperdarker_ex.util;

import com.berlium.deeperdarker_ex.content.EXItems;
import com.kyanite.deeperdarker.DeeperDarker;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;

import static com.kyanite.deeperdarker.util.DDCreativeTab.DEEPER_DARKER;

public class EXCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DeeperDarker.MOD_ID);
    public static void buildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if(event.getTab() == DEEPER_DARKER.get()) {
            event.accept(EXItems.SLIGHT_EPITOKE);
        }
    }
}
