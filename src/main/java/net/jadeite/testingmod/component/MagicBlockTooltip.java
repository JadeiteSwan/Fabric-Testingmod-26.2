package net.jadeite.testingmod.component;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record MagicBlockTooltip() implements TooltipProvider {

    public static final Codec<MagicBlockTooltip> CODEC =
            Codec.BOOL.xmap(
                    ignored -> new MagicBlockTooltip(),
                    ignored -> false);

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag flag, DataComponentGetter components) {
        tooltip.accept(Component.translatable("tooltip.testingmod.magic_block"));
    }
}