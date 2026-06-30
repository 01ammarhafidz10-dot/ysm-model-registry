package com.example.examplemod.datagen;

import com.example.examplemod.init.ItemInit;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        // Shaped recipe for Town Hall block: 4x Smooth Stone, 2x Iron Ingots, 1x Book, 2x Planks
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ItemInit.TOWN_HALL_ITEM.get())
                .pattern("PBP")
                .pattern("I I")
                .pattern("SSS")
                .define('P', ItemTags.PLANKS)
                .define('B', Items.BOOK)
                .define('I', Items.IRON_INGOT)
                .define('S', Items.SMOOTH_STONE)
                .unlockedBy("has_book", has(Items.BOOK))
                .save(recipeOutput);
    }
}
