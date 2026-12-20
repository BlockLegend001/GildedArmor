package com.blocklegend001.gildedarmor;

import com.blocklegend001.gildedarmor.platform.Services;

public class CommonClass {
    public static void init() {
        if (Services.PLATFORM.isModLoaded("gildedarmor")) {
            Constants.LOG.info("GildedArmor Loaded!");
        }
    }
}