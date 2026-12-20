package com.blocklegend001.gildedarmor.item;

import com.blocklegend001.gildedarmor.Constants;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID);

    public static final DeferredItem<Item> GILDED_NETHERITE_HELMET = ITEMS.register("gilded_netherite_helmet", () -> ModItems.GILDED_NETHERITE_HELMET);
    public static final DeferredItem<Item> GILDED_NETHERITE_CHESTPLATE = ITEMS.register("gilded_netherite_chestplate", () -> ModItems.GILDED_NETHERITE_CHESTPLATE);
    public static final DeferredItem<Item> GILDED_NETHERITE_LEGGINGS = ITEMS.register("gilded_netherite_leggings", () -> ModItems.GILDED_NETHERITE_LEGGINGS);
    public static final DeferredItem<Item> GILDED_NETHERITE_BOOTS = ITEMS.register("gilded_netherite_boots", () -> ModItems.GILDED_NETHERITE_BOOTS);

}
