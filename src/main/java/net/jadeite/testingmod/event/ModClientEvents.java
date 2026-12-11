package net.jadeite.testingmod.event;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.jadeite.testingmod.TestingMod;
import net.jadeite.testingmod.attachment.ModAttachmentTypes;
import net.jadeite.testingmod.keybind.ModKeyMappings;
import net.jadeite.testingmod.networking.packet.TestPayloadC2S;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ModClientEvents {

    public static void onEndTick(Minecraft client) {
        while(ModKeyMappings.CHEESE_BLAST.consumeClick()) {
            client.player.sendSystemMessage(Component.literal("CHEESE BLAST!"));
            ClientPlayNetworking.send(new TestPayloadC2S("Magic cow", 1));
        }
    }

    public static void addFirstHudElement(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker tracker) {
        int x = guiGraphicsExtractor.guiWidth() / 2;
        int y = guiGraphicsExtractor.guiHeight();

        if(!Minecraft.getInstance().player.isCreative() && !Minecraft.getInstance().player.isSpectator() && Minecraft.getInstance().player.hasAttached(ModAttachmentTypes.MANA)) {
            for(int i = 0; i < 5; i++) {
                guiGraphicsExtractor.blitSprite(RenderPipelines.GUI_OPAQUE_TEXTURED_BACKGROUND, Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, "mana_icon_bg"), 16, 16, 0, 0, x - 95 + i * 18, y - 55, 16, 16);
            }
        }

        if(!Minecraft.getInstance().player.isCreative() && !Minecraft.getInstance().player.isSpectator() && Minecraft.getInstance().player.hasAttached(ModAttachmentTypes.MANA)) {
            for(int i = 0; i < Minecraft.getInstance().player.getAttached(ModAttachmentTypes.MANA); i++) {
                guiGraphicsExtractor.blitSprite(RenderPipelines.GUI_OPAQUE_TEXTURED_BACKGROUND, Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, "mana_icon"), 16, 16, 0, 0, x - 95 + i * 18, y - 55, 16, 16);
            }
        }
    }
}