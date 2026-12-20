package com.blocklegend001.gildedarmor;

import com.blocklegend001.gildedarmor.config.ModConfig;
import com.blocklegend001.gildedarmor.item.ModCreativeModTabs;
import com.blocklegend001.gildedarmor.item.ModItemRegistry;
import net.fabricmc.api.ModInitializer;

public class GildedArmor implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        ModConfig.loadConfig();
        ModItemRegistry.registerItems();
        ModCreativeModTabs.registerTabs();
    }
}
