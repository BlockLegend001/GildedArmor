package com.blocklegend001.gildedarmor;

import com.blocklegend001.gildedarmor.config.ModConfig;
import com.blocklegend001.gildedarmor.item.ModCreativeModTabs;
import com.blocklegend001.gildedarmor.item.ModItemRegistry;
import com.blocklegend001.gildedarmor.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class GildedArmor {

    public GildedArmor(IEventBus eventBus) {
        CommonClass.init();
        ModConfig.loadConfig();
        ModItemRegistry.ITEMS.register(eventBus);
        ModCreativeModTabs.TABS.register(eventBus);
    }
}