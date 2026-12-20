package com.blocklegend001.gildedarmor.item;

import com.blocklegend001.gildedarmor.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModItemRegistry {
    public static void registerItems() {
        Registry.register(BuiltInRegistries.ITEM, id("gilded_netherite_helmet"), ModItems.GILDED_NETHERITE_HELMET);
        Registry.register(BuiltInRegistries.ITEM, id("gilded_netherite_chestplate"), ModItems.GILDED_NETHERITE_CHESTPLATE);
        Registry.register(BuiltInRegistries.ITEM, id("gilded_netherite_leggings"), ModItems.GILDED_NETHERITE_LEGGINGS);
        Registry.register(BuiltInRegistries.ITEM, id("gilded_netherite_boots"), ModItems.GILDED_NETHERITE_BOOTS);
    }

    private static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(Constants.MOD_ID, name);
    }
}
