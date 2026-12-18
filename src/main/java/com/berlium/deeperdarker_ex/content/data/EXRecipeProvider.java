package com.berlium.deeperdarker_ex.content.data;

import com.berlium.deeperdarker_ex.DeeperDarkerEX;
import com.berlium.deeperdarker_ex.content.EXBlocks;
import com.kyanite.deeperdarker.content.DDBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class EXRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public EXRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> pWriter) {

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.PURPLE_DYE, 1)
                .requires(EXBlocks.CAGE_FLOWER.get())
                .unlockedBy(getHasName(EXBlocks.CAGE_FLOWER.get()), has(EXBlocks.CAGE_FLOWER.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(DeeperDarkerEX.MODID, "purple_dye_from_cage_flower"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.CYAN_DYE, 1)
                .requires(DDBlocks.LILY_FLOWER.get())
                .unlockedBy(getHasName(DDBlocks.LILY_FLOWER.get()), has(DDBlocks.LILY_FLOWER.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(DeeperDarkerEX.MODID, "cyan_dye_from_lily_flower"));
    }
}