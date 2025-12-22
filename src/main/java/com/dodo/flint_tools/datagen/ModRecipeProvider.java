package com.dodo.flint_tools.datagen;

import com.dodo.flint_tools.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FlintPickaxe.get())
                .pattern("fff")
                .pattern(" s ")
                .pattern(" s ")
                .define('f', Items.FLINT)
                .define('s',Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FlintAxe.get())
                .pattern("ff ")
                .pattern("fs ")
                .pattern(" s ")
                .define('f', Items.FLINT)
                .define('s',Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FlintSword.get())
                .pattern(" f ")
                .pattern(" f ")
                .pattern(" s ")
                .define('f', Items.FLINT)
                .define('s',Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FlintShovel.get())
                .pattern(" f ")
                .pattern(" s ")
                .pattern(" s ")
                .define('f', Items.FLINT)
                .define('s',Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FlintHoe.get())
                .pattern("ff ")
                .pattern(" s ")
                .pattern(" s ")
                .define('f', Items.FLINT)
                .define('s',Items.STICK)
                .unlockedBy("has_flint", has(Items.FLINT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CopperPickaxe.get())
                .pattern("ccc")
                .pattern(" s ")
                .pattern(" s ")
                .define('c', Items.COPPER_INGOT)
                .define('s',Items.STICK)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CopperAxe.get())
                .pattern("cc ")
                .pattern("cs ")
                .pattern(" s ")
                .define('c', Items.COPPER_INGOT)
                .define('s',Items.STICK)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CopperSword.get())
                .pattern(" c ")
                .pattern(" c ")
                .pattern(" s ")
                .define('c', Items.COPPER_INGOT)
                .define('s',Items.STICK)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CopperShovel.get())
                .pattern(" c ")
                .pattern(" s ")
                .pattern(" s ")
                .define('c', Items.COPPER_INGOT)
                .define('s',Items.STICK)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CopperHoe.get())
                .pattern("cc ")
                .pattern(" s ")
                .pattern(" s ")
                .define('c', Items.COPPER_INGOT)
                .define('s',Items.STICK)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(recipeOutput);

    }

}
