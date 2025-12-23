package com.dodoboyo.flint_tools.datagen;

import com.dodoboyo.flint_tools.item.ModItems;
import com.dodoboyo.flint_tools.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FlintPickaxe.get())
                .pattern("fc")
                .pattern("sf")
                .define('f', Items.FLINT)
                .define('c', ModTags.Items.TOOL_STRINGS)
                .define('s', Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FlintAxe.get())
                .pattern("cf")
                .pattern("sf")
                .define('f', Items.FLINT)
                .define('c', ModTags.Items.TOOL_STRINGS)
                .define('s', Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);
    }
}
