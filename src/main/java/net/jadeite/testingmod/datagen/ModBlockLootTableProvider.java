package net.jadeite.testingmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.block.custom.CheeseBerryBushBlock;
import net.jadeite.testingmod.block.custom.CheeseCropBlock;
import net.jadeite.testingmod.item.ModItems;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {

    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        var enchantments = this.enchantments;

        // BLOCKS
        dropSelf(ModBlocks.CHEESE_BLOCK);
        dropSelf(ModBlocks.RAW_CHEESE_BLOCK);
        dropSelf(ModBlocks.MAGIC_BLOCK);
        dropSelf(ModBlocks.CHEESE_LAMP);
        dropSelf(ModBlocks.COLORED_LEAVES);

        // ORES
        add(ModBlocks.CHEESE_ORE, createOreDrop(ModBlocks.CHEESE_ORE, ModItems.RAW_CHEESE_ITEM));
        add(ModBlocks.BOUNTIFUL_CHEESE_ORE, createMultipleOreDrops(ModBlocks.BOUNTIFUL_CHEESE_ORE, ModItems.RAW_CHEESE_ITEM, 3, 5));

        // STAIRS AND SLABS
        dropSelf(ModBlocks.CHEESE_STAIRS);
        add(ModBlocks.CHEESE_SLAB, this::createSlabItemTable);

        // FENCES AND WALLS
        dropSelf(ModBlocks.CHEESE_FENCE);
        dropSelf(ModBlocks.CHEESE_FENCE_GATE);
        dropSelf(ModBlocks.CHEESE_WALL);

        // DOORS AND TRAPDOORS
        add(ModBlocks.CHEESE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.CHEESE_TRAPDOOR);

        // REDSTONE BLOCKS
        dropSelf(ModBlocks.CHEESE_BUTTON);
        dropSelf(ModBlocks.CHEESE_PRESSURE_PLATE);

        // CROPS
        MatchBlock.blockMatches(this.blocks, ModBlocks.CHEESE_CROP,
                StatePropertiesPredicate.Builder.properties()
                        .hasProperty(CheeseCropBlock.AGE, CheeseCropBlock.MAX_AGE));

        this.add(ModBlocks.CHEESE_BERRY_BUSH, block -> this.applyExplosionDecay(block, LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .when(MatchBlock.blockMatches(this.blocks, ModBlocks.CHEESE_BERRY_BUSH, StatePropertiesPredicate.Builder.properties().hasProperty(CheeseBerryBushBlock.AGE, 3)))
                                .add(LootItem.lootTableItem(ModItems.CHEESE_BERRIES))
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 3)))
                                .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                ).withPool(LootPool.lootPool()
                        .when(MatchBlock.blockMatches(this.blocks, ModBlocks.CHEESE_BERRY_BUSH, StatePropertiesPredicate.Builder.properties().hasProperty(CheeseBerryBushBlock.AGE, 2)))
                        .add(LootItem.lootTableItem(ModItems.CHEESE_BERRIES))
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE))))));

        add(ModBlocks.RICE_CROP, createCropDrops(ModBlocks.RICE_CROP, ModItems.RICE_SEEDS, ModItems.RICE_SEEDS, MatchBlock.blockMatches(this.blocks, ModBlocks.RICE_CROP, StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, CropBlock.MAX_AGE))));

        // FLOWERS
        dropSelf(ModBlocks.CHEESE_FLOWER);
        add(ModBlocks.POTTED_CHEESE_FLOWER, createPotFlowerItemTable(ModBlocks.CHEESE_FLOWER));
    }

    // Multiple block drops with range
    public LootTable.Builder createMultipleOreDrops(
            final Block block, Item item, int minDrops, int maxDrops) {
                    HolderGetter<Enchantment> enchantments = this.enchantments;
                    return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block, LootItem.lootTableItem(item)
                            .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrops, maxDrops)))
                            .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }
}