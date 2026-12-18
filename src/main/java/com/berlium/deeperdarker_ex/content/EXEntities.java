package com.berlium.deeperdarker_ex.content;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.berlium.deeperdarker_ex.content.entity.projectile.ThrownEpitoke;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// Odd
public class EXEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DeeperDarkerEX.MODID);
    public static final RegistryObject<EntityType<ThrownEpitoke>> THROWNEPITOKE = ENTITIES.register(
            "slight_epitoke",
            () -> EntityType.Builder.<ThrownEpitoke>of(ThrownEpitoke::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10).build("slight_epitoke"));
}