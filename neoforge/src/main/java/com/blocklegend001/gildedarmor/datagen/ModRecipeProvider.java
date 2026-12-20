package com.blocklegend001.gildedarmor.datagen;

import com.blocklegend001.gildedarmor.Constants;
import com.blocklegend001.gildedarmor.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.NonNull;

import java.util.Set;

public class ModRecipeProvider extends RecipeProvider {
    private final HolderGetter<Item> items;

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput)
    {
        super(recipeOutput, advancementOutput);
        this.items = recipeOutput.lookup(Registries.ITEM);
    }

    @Override
    protected void buildRecipes() {
        gildedSmithing(Items.NETHERITE_HELMET, ModItems.GILDED_NETHERITE_HELMET, "gilded_netherite_helmet");
        gildedSmithing(Items.NETHERITE_CHESTPLATE, ModItems.GILDED_NETHERITE_CHESTPLATE, "gilded_netherite_chestplate");
        gildedSmithing(Items.NETHERITE_LEGGINGS, ModItems.GILDED_NETHERITE_LEGGINGS, "gilded_netherite_leggings");
        gildedSmithing(Items.NETHERITE_BOOTS, ModItems.GILDED_NETHERITE_BOOTS, "gilded_netherite_boots");
    }

    private void gildedSmithing(Item base, Item result, String name) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(base),
                        Ingredient.of(Items.GOLD_INGOT),
                        RecipeCategory.COMBAT,
                        result)
                .unlocks(getHasName(base), has(base))
                .save(output, Constants.MOD_ID + ":" + name);
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public @NonNull Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter bootstrap) {
                new ModRecipeProvider(bootstrap.get(Registries.RECIPE), bootstrap.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }
}
