package net.jadeite.testingmod.item.custom;

import net.jadeite.testingmod.attachment.ModAttachmentTypes;
import net.jadeite.testingmod.block.ModBlocks;
import net.jadeite.testingmod.data.ModDataComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Map;
import java.util.function.Consumer;

public class ChiselItem extends Item {

    private static final Map<Block, Block> CHISEL_MAP =
            Map.of(
                    Blocks.STONE, Blocks.STONE_BRICKS,
                    ModBlocks.CHEESE_BLOCK, ModBlocks.RAW_CHEESE_BLOCK,
                    ModBlocks.RAW_CHEESE_BLOCK, Blocks.DIAMOND_BLOCK
            );

    public ChiselItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if(CHISEL_MAP.containsKey(clickedBlock)) {

            if(context.getPlayer().hasAttached(ModAttachmentTypes.MANA) && context.getPlayer().getAttached(ModAttachmentTypes.MANA) <= 0) {
                context.getPlayer().sendSystemMessage(Component.literal("Not enough mana!"));
            }

            if(!level.isClientSide() && context.getPlayer().hasAttached(ModAttachmentTypes.MANA) && context.getPlayer().getAttached(ModAttachmentTypes.MANA) > 0) {
                level.setBlockAndUpdate(context.getClickedPos(), CHISEL_MAP.get(clickedBlock).defaultBlockState());

                context.getItemInHand().hurtAndBreak(1, context.getPlayer(), context.getHand());

                context.getItemInHand().set(ModDataComponents.COORDINATES, context.getClickedPos());
                context.getPlayer().setAttached(ModAttachmentTypes.MANA, context.getPlayer().getAttached(ModAttachmentTypes.MANA) - 1);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if(Minecraft.getInstance().hasShiftDown()) {
            builder.accept(Component.translatable("tooltip.testingmod.chisel.shift_down"));
        } else {
            builder.accept(Component.translatable("tooltip.testingmod.chisel"));
        }

        if(itemStack.get(ModDataComponents.COORDINATES) != null) {
            builder.accept(Component.literal("Last block changed at: " + itemStack.get(ModDataComponents.COORDINATES)));
        }

        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}