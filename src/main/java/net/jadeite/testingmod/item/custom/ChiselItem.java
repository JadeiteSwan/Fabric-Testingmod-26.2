package net.jadeite.testingmod.item.custom;

import net.jadeite.testingmod.attachment.handler.ManaHandler;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.data.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;

public class ChiselItem extends Item {

    private static final Map<Block, Block> CHISEL_MAP =
            Map.of(
                    Blocks.STONE, Blocks.STONE_BRICKS,
                    ModBlocks.CHEESE_BLOCK, ModBlocks.RAW_CHEESE_BLOCK,
                    ModBlocks.RAW_CHEESE_BLOCK, Blocks.DIAMOND_BLOCK);

    public ChiselItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if(CHISEL_MAP.containsKey(clickedBlock)) {

            if(!ManaHandler.hasPlayerManaLeft(context.getPlayer())) {
                context.getPlayer().sendSystemMessage(Component.literal("Not enough mana!"));
            }

            if(!level.isClientSide() && ManaHandler.hasPlayerManaLeft(context.getPlayer())) {
                level.setBlock(context.getClickedPos(), CHISEL_MAP.get(clickedBlock).defaultBlockState(), 3);

                context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ((ServerPlayer) context.getPlayer()),
                        item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

                context.getItemInHand().set(ModDataComponents.COORDINATES, context.getClickedPos());
                ManaHandler.removeMana(((ServerPlayer) context.getPlayer()), 1);
            }
        }
        return InteractionResult.SUCCESS;
    }
}