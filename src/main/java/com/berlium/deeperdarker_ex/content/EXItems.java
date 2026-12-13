package com.berlium.deeperdarker_ex.content;
import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@SuppressWarnings("unused")
public class EXItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DeeperDarkerEX.MODID);
    public static final RegistryObject<Item> SLIGHT_EPITOKE = ITEMS.register("slight_epitoke", () -> new Item(new Item.Properties()));
}
