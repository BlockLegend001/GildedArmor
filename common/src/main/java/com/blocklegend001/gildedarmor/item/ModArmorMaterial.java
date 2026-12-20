package com.blocklegend001.gildedarmor.item;

import com.blocklegend001.gildedarmor.config.ModConfig;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.EnumMap;

public class ModArmorMaterial {
    public static final ArmorMaterial GILDED_NETHERITE = register(37, Util.make(new EnumMap<>(ArmorType.class), (attribute) -> {
        attribute.put(ArmorType.BOOTS, ModConfig.protectionValueGildedBoots);
        attribute.put(ArmorType.LEGGINGS, ModConfig.protectionValueGildedLeggings);
        attribute.put(ArmorType.CHESTPLATE, ModConfig.protectionValueGildedChestplate);
        attribute.put(ArmorType.HELMET, ModConfig.protectionValueGildedHelmet);
        attribute.put(ArmorType.BODY, ModConfig.protectionValueGildedBody);
    }), ModConfig.enchantmentValueGildedArmor, ModConfig.toughnessValueGildedArmor, ModConfig.knockbackResistanceValueGildedArmor, ItemTags.REPAIRS_NETHERITE_ARMOR, ModEquipmentAssets.GILDED_KEY);

    private static ArmorMaterial register(int durability, EnumMap<ArmorType, Integer> typeProtections, int enchantability, float toughness, float knockbackResistance, TagKey<Item> repairIngredient, ResourceKey<EquipmentAsset> equipmentAsset) {
        Holder<SoundEvent> equipSound = SoundEvents.ARMOR_EQUIP_NETHERITE;

        EnumMap<ArmorType, Integer> typeMap = new EnumMap<>(ArmorType.class);
        for (ArmorType type : ArmorType.values())
        {
            typeMap.put(type, typeProtections.get(type));
        }

        return new ArmorMaterial(durability, typeProtections, enchantability, equipSound, toughness, knockbackResistance, repairIngredient, equipmentAsset);
    }

    private ModArmorMaterial() {}
}