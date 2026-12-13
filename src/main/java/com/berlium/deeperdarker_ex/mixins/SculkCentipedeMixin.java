package com.berlium.deeperdarker_ex.mixins;


import com.kyanite.deeperdarker.content.DDItems;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SculkCentipede.class)
public abstract class SculkCentipedeMixin extends Monster implements NeutralMob, Animal {

    @Unique
    private boolean deeperdarker_ex$isFood(ItemStack itemStack) {
        return itemStack.is(DDItems.SOUL_DUST.get());
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new BreedGoal(this, 0.8));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0, Ingredient.of(DDItems.SOUL_DUST.get()), false));
    }


    protected SculkCentipedeMixin(EntityType<? extends Monster> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
    }
}