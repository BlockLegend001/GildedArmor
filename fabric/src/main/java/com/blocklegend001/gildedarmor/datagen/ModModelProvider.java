package com.blocklegend001.gildedarmor.datagen;

import com.blocklegend001.gildedarmor.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

import java.util.Map;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateTrimmableItem(ModItems.GILDED_NETHERITE_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModelGenerator.generateTrimmableItem(ModItems.GILDED_NETHERITE_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModelGenerator.generateTrimmableItem(ModItems.GILDED_NETHERITE_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModelGenerator.generateTrimmableItem(ModItems.GILDED_NETHERITE_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
    }
}