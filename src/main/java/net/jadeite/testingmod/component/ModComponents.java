package net.jadeite.testingmod.component;

import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.jadeite.testingmod.TestingMod;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModComponents {

    public static final DataComponentType<MagicBlockTooltip> MAGIC_BLOCK_TOOLTIP = Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, "magic_block_tooltip"), DataComponentType.<MagicBlockTooltip>builder().persistent(MagicBlockTooltip.CODEC).build());

    public static void registerModComponents() {

        ItemComponentTooltipProviderRegistry.addLast(MAGIC_BLOCK_TOOLTIP);

        TestingMod.LOGGER.info("Registering mod components for " + TestingMod.MOD_ID);
    }
}