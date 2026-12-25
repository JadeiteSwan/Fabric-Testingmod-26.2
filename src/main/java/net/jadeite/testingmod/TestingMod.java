package net.jadeite.testingmod;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.jadeite.testingmod.attachment.ModAttachmentTypes;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.consumeeffect.ModConsumeEffects;
import net.jadeite.testingmod.creativemodetab.ModCreativeModeTabs;
import net.jadeite.testingmod.data.ModDataComponents;
import net.jadeite.testingmod.event.ModServerEvents;
import net.jadeite.testingmod.item.ModItems;
import net.jadeite.testingmod.keybind.ModKeyMappings;
import net.jadeite.testingmod.loot.ModLootTableModifier;
import net.jadeite.testingmod.networking.ModPackets;
import net.jadeite.testingmod.registries.ModCompostables;
import net.jadeite.testingmod.registries.ModFuels;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestingMod implements ModInitializer {
	public static final String MOD_ID = "testingmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModFuels.registerFuels();
		ModDataComponents.registerDataComponents();
		ModPackets.registerPackets();
		ModAttachmentTypes.registerModAttachments();
		ModConsumeEffects.registerModConsumeEffects();
		ModCompostables.registerCompostables();

		LootTableEvents.MODIFY.register(ModLootTableModifier::modifyLootTables);

		ServerPlayerEvents.JOIN.register(ModServerEvents::onPlayerJoin);
		ServerPlayerEvents.COPY_FROM.register(ModServerEvents::onPlayerCopyFrom);
		ServerPlayerEvents.AFTER_RESPAWN.register(ModServerEvents::onPlayerAfterRespawn);
	}

	// Removable?
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}