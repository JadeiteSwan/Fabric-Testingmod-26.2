package net.jadeite.testingmod.registries;

import net.fabricmc.fabric.api.registry.CompostableRegistry;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.item.ModItems;

public class ModCompostables {

    public static void registerCompostables() {
        CompostableRegistry.INSTANCE.add(ModItems.MELTED_CHEESE, 0.85f);
        CompostableRegistry.INSTANCE.add(ModItems.CHEESE_SEEDS, 0.2f);
        CompostableRegistry.INSTANCE.add(ModBlocks.CHEESE_FLOWER, 0.3f);
        CompostableRegistry.INSTANCE.add(ModItems.CHEESE_BERRIES, 0.2f);
    }
}