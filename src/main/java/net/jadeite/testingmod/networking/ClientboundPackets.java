package net.jadeite.testingmod.networking;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.jadeite.testingmod.attachment.ModAttachmentTypes;
import net.jadeite.testingmod.networking.packet.ManaPayloadS2C;

public class ClientboundPackets {
    public static void handleManaPayload(ManaPayloadS2C manaPayload, ClientPlayNetworking.Context context) {
        context.player().setAttached(ModAttachmentTypes.MANA, manaPayload.newValue());
    }
}