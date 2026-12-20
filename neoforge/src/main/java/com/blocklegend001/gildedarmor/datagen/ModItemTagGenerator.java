package com.blocklegend001.gildedarmor.datagen;

import com.blocklegend001.gildedarmor.item.ModItems;
import com.blocklegend001.gildedarmor.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.VanillaItemTagsProvider;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends VanillaItemTagsProvider {
    public ModItemTagGenerator(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(packOutput, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.GILDED_NETHERITE)
                .add(ModItems.GILDED_NETHERITE_BOOTS.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_CHESTPLATE.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_HELMET.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_LEGGINGS.builtInRegistryHolder().key());

        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.GILDED_NETHERITE_BOOTS.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_CHESTPLATE.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_HELMET.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_LEGGINGS.builtInRegistryHolder().key());

        this.tag(ItemTags.ARMOR_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_BOOTS.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_CHESTPLATE.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_HELMET.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_LEGGINGS.builtInRegistryHolder().key());

        this.tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_BOOTS.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_CHESTPLATE.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_HELMET.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_LEGGINGS.builtInRegistryHolder().key());

        this.tag(ItemTags.EQUIPPABLE_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_BOOTS.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_CHESTPLATE.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_HELMET.builtInRegistryHolder().key())
                .add(ModItems.GILDED_NETHERITE_LEGGINGS.builtInRegistryHolder().key());

        this.tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_BOOTS.builtInRegistryHolder().key());

        this.tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_HELMET.builtInRegistryHolder().key());

        this.tag(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_LEGGINGS.builtInRegistryHolder().key());

        this.tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(ModItems.GILDED_NETHERITE_CHESTPLATE.builtInRegistryHolder().key());
    }
}
