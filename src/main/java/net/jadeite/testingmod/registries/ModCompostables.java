package net.jadeite.testingmod.registries;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.jadeite.testingmod.TestingMod;
import net.jadeite.testingmod.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public class ModCompostables {

    public static void registerCompostables() {
        DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
            modifyContext.modify(ModItems.MELTED_CHEESE, builder ->
                    builder.set(DataComponents.COMPOSTABLE,
                            new Compostable(new ResolvableInt.Constant(85))));

            modifyContext.modify(ModItems.CHEESE_SEEDS, builder ->
                    builder.set(DataComponents.COMPOSTABLE,
                            new Compostable(new ResolvableInt.Constant(20))));

            modifyContext.modify(BuiltInRegistries.ITEM.get(
                    Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, "cheese_flower")
            ).orElseThrow().value(), builder ->
                    builder.set(DataComponents.COMPOSTABLE,
                            new Compostable(new ResolvableInt.Constant(30))));

            modifyContext.modify(ModItems.CHEESE_BERRIES, builder ->
                    builder.set(DataComponents.COMPOSTABLE,
                            new Compostable(new ResolvableInt.Constant(20))));
        });
    }
}