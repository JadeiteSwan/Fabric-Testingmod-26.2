package net.jadeite.testingmod.attachment;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.jadeite.testingmod.TestingMod;
import net.minecraft.resources.Identifier;

public class ModAttachmentTypes {
    public static final AttachmentType<Integer> MANA = AttachmentRegistry.createPersistent(Identifier.fromNamespaceAndPath(TestingMod.MOD_ID, "mana"), Codec.INT);

    public static void registerModAttachments() {
        TestingMod.LOGGER.info("Registering Mod Attachments for " + TestingMod.MOD_ID);
    }
}