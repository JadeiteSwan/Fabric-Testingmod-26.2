package net.jadeite.testingmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.jadeite.testingmod.TestingMod;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.food.ModFoods;
import net.jadeite.testingmod.item.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

import java.util.function.Function;

public class ModItems {

    // ITEMS
    public static final Item CHEESE_ITEM = registerItem("cheese_item", Item::new /* properties -> new Item(properties.)*/);
    public static final Item RAW_CHEESE_ITEM = registerItem("raw_cheese_item", Item::new);
    public static final Item COAL_CHEESE = registerItem("coal_cheese", properties -> new Item(properties.stacksTo(8).component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(2400), ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)))));

    public static final Item CHEESE_SEEDS = registerItem("cheese_seeds", properties -> new BlockItem(ModBlocks.CHEESE_CROP, properties.useItemDescriptionPrefix()));
    public static final Item RICE_SEEDS = registerItem("rice_seeds", properties -> new WaterCropBlockItem(ModBlocks.RICE_CROP, properties.useItemDescriptionPrefix()));

    // COMPLEX ITEMS
    public static final Item CHISEL = registerItem("chisel", properties -> new ChiselItem(properties.durability(64)));

    // FOODS
    public static final Item MELTED_CHEESE = registerItem("melted_cheese", properties -> new Item(properties.food(ModFoods.MELTED_CHEESE, ModFoods.MELTED_CHEESE_EFFECT)));
    public static final Item CHEESE_BERRIES = registerItem("cheese_berries", properties -> new BlockItem(ModBlocks.CHEESE_BERRY_BUSH, properties.food(ModFoods.CHEESE_BERRIES, ModFoods.CHEESE_BERRIES_EFFECT).useItemDescriptionPrefix()));

    // TOOLS AND WEAPONS

    public static final Item CHEESE_SWORD = registerItem("cheese_sword", properties -> new Item(properties.sword(ModToolMaterials.CHEESE, 4, -3f)));
    public static final Item CHEESE_PICKAXE = registerItem("cheese_pickaxe", properties -> new Item(properties.pickaxe(ModToolMaterials.CHEESE, 1, -2.8f)));
    public static final Item CHEESE_AXE = registerItem("cheese_axe", properties -> new Item(properties.axe(ModToolMaterials.CHEESE, 5, -3.4f)));
    public static final Item CHEESE_SHOVEL = registerItem("cheese_shovel", properties -> new Item(properties.shovel(ModToolMaterials.CHEESE, 1, -2.8f)));
    public static final Item CHEESE_HOE = registerItem("cheese_hoe", properties -> new Item(properties.hoe(ModToolMaterials.CHEESE, 1, -2.8f)));
    public static final Item CHEESE_SPEAR = registerItem("cheese_spear", properties -> new Item(properties.spear(ModToolMaterials.CHEESE, 0.95f, -0.95f, 0.6f, 2.5f, 11.0f, 6.75f, 5.1f, 11.25f, 4.6f)));
    public static final Item CHEESE_PAXEL = registerItem("cheese_paxel", properties -> new PaxelItem(ModToolMaterials.CHEESE, 2, -2.5f, properties));
    public static final Item CHEESE_HAMMER = registerItem("cheese_hammer", properties -> new HammerItem(properties.pickaxe(ModToolMaterials.CHEESE, 4, -3f)));

    // EQUIPMENT

    public static final Item CHEESE_HELMET = registerItem("cheese_helmet", properties -> new ModArmorEffectItem(properties.humanoidArmor(ModArmorMaterials.CHEESE_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final Item CHEESE_CHESTPLATE = registerItem("cheese_chestplate", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CHEESE_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final Item CHEESE_LEGGINGS = registerItem("cheese_leggings", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CHEESE_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final Item CHEESE_BOOTS = registerItem("cheese_boots", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CHEESE_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static final Item CHEESE_HORSE_ARMOR = registerItem("cheese_horse_armor", properties -> new Item(properties.horseArmor(ModArmorMaterials.CHEESE_ARMOR_MATERIAL)));

    public static final Item CHEESE_BOW = registerItem("cheese_bow", properties -> new BowItem(properties.durability(500)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, name), function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, name)))));
    }

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void registerModItems() {
        TestingMod.LOGGER.info("Registering Mod Items for " + TestingMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            output.accept(CHEESE_ITEM);
            output.accept(RAW_CHEESE_ITEM);
        });
    }
}