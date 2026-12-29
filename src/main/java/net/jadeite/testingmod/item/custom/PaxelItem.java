package net.jadeite.testingmod.item.custom;

import com.google.common.collect.ImmutableList;
import net.jadeite.testingmod.tags.ModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.*;

public class PaxelItem extends Item {

    public PaxelItem(ToolMaterial toolMaterial, float attackDamageBaseline, float attackSpeedBaseline, Properties properties) {
        super(properties.tool(toolMaterial, ModTags.Blocks.PAXEL_MINEABLE, attackDamageBaseline, attackSpeedBaseline, 1f).delayedComponent(DataComponents.BLOCK_TRANSFORMER, context ->
                        Holder.direct(new BlockTransformer(
                                ImmutableList.<BlockTransformer.BlockTransformData>builder()
                                        .addAll(context.getOrThrow(BlockTransformers.AXE).value().transforms())
                                        .addAll(context.getOrThrow(BlockTransformers.SHOVEL).value().transforms())
                                        .build()))));
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        if (playerHasShieldUseIntent(pContext)) {
            return InteractionResult.PASS;
        }
        return super.useOn(pContext);
    }

    private static boolean playerHasShieldUseIntent(UseOnContext context) {
        Player player = context.getPlayer();
        return player != null && context.getHand() == InteractionHand.MAIN_HAND && player.getOffhandItem().is(Items.SHIELD) && !player.isSecondaryUseActive();
    }
}