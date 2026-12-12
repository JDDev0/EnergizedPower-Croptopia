package me.jddev0.epct.datagen;

import me.jddev0.epct.EnergizedPowerCTMod;
import me.jddev0.epct.datagen.recipe.ModRecipeGenerator;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = EnergizedPowerCTMod.MODID)
public class EnergizedPowerCTDataGenerators {
    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeGenerator::new);
    }
}
