package com.blocklegend001.gildedarmor.item;

import com.blocklegend001.gildedarmor.Constants;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModTabs {

    public static void registerTabs() {
        ResourceKey<CreativeModeTab> tab = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "tab"));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tab, FabricCreativeModeTab.builder()
                .icon(() -> new ItemStack(ModItems.GILDED_NETHERITE_HELMET))
                .title(Component.translatable("itemGroup.gildedarmortab"))
                .displayItems((context, entries) -> {
                    entries.accept(ModItems.GILDED_NETHERITE_HELMET);
                    entries.accept(ModItems.GILDED_NETHERITE_CHESTPLATE);
                    entries.accept(ModItems.GILDED_NETHERITE_LEGGINGS);
                    entries.accept(ModItems.GILDED_NETHERITE_BOOTS);
                })
                .build());
    }
}