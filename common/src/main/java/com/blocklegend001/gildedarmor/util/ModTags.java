package com.blocklegend001.gildedarmor.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static com.blocklegend001.gildedarmor.Constants.MOD_ID;

public class ModTags {
    public static final TagKey<Item> GILDED_NETHERITE = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "gilded_netherite"));
}
