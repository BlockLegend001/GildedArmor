package com.blocklegend001.gildedarmor.datagen;

import com.blocklegend001.gildedarmor.Constants;
import com.blocklegend001.gildedarmor.GildedArmor;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class DataGenerators {
    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event) {
        event.addProvider((output, lookupProvider) -> new ModBlockTagGenerator(output, lookupProvider, Constants.MOD_ID));
        event.addProvider(ModItemTagGenerator::new);
        event.addProvider(output -> new ModEquipmentAssetProvider(output, Constants.MOD_ID));
        event.addProvider(output -> new ModItemModelProvider(output, Constants.MOD_ID));
    }

    @SubscribeEvent
    public static void onGatherDataRegistryEntries(final GatherDataRegistryEntriesEvent event) {
        event.gatherFor(Constants.MOD_ID)
                .add(ModRecipeProvider.create());
    }
}