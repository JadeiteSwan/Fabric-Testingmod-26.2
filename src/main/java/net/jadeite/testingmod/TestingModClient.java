package net.jadeite.testingmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.data.ModDataComponents;
import net.jadeite.testingmod.event.ModClientEvents;
import net.jadeite.testingmod.item.ModItems;
import net.jadeite.testingmod.keybind.ModKeyMappings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;

public class TestingModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModKeyMappings.registerKeys();

        ClientTickEvents.END_CLIENT_TICK.register(ModClientEvents::onEndTick);

        HudElementRegistry.addFirst(Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, "mana_display"), ModClientEvents::addFirstHudElement);

        BlockColorRegistry.register(List.of(BlockTintSources.foliage()), ModBlocks.COLORED_LEAVES);

        ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> {
            if (stack.is(ModItems.CHISEL)) {
                if (Minecraft.getInstance().hasShiftDown()) {
                    lines.add(Component.translatable("tooltip.testingmod.chisel.shift_down"));
                } else {
                    lines.add(Component.translatable("tooltip.testingmod.chisel"));
                }
                if (stack.get(ModDataComponents.COORDINATES) != null) {
                    lines.add(Component.literal("Last block changed at: " + stack.get(ModDataComponents.COORDINATES)));
                }
            }

            if (stack.is(ModItems.MELTED_CHEESE)) {
                lines.add(Component.translatable("tooltip.testingmod.melted_cheese"));
            }
        });
    }
}