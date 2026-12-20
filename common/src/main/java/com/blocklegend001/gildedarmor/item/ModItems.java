package com.blocklegend001.gildedarmor.item;

import com.blocklegend001.gildedarmor.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;

public class ModItems {

    public static final GildedArmorItem GILDED_NETHERITE_HELMET = new GildedArmorItem(
            new Item.Properties()
                    .humanoidArmor(ModArmorMaterial.GILDED_NETHERITE, ArmorType.HELMET)
                    .setId(key("gilded_netherite_helmet")));

    public static final GildedArmorItem GILDED_NETHERITE_CHESTPLATE = new GildedArmorItem(
            new Item.Properties()
                    .humanoidArmor(ModArmorMaterial.GILDED_NETHERITE, ArmorType.CHESTPLATE)
                    .setId(key("gilded_netherite_chestplate")));

    public static final GildedArmorItem GILDED_NETHERITE_LEGGINGS = new GildedArmorItem(
            new Item.Properties()
                    .humanoidArmor(ModArmorMaterial.GILDED_NETHERITE, ArmorType.LEGGINGS)
                    .setId(key("gilded_netherite_leggings")));

    public static final GildedArmorItem GILDED_NETHERITE_BOOTS = new GildedArmorItem(
            new Item.Properties()
                    .humanoidArmor(ModArmorMaterial.GILDED_NETHERITE, ArmorType.BOOTS)
                    .setId(key("gilded_netherite_boots")));

    private static ResourceKey<Item> key(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }
}