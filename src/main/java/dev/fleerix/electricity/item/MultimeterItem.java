package dev.fleerix.electricity.item;

import dev.fleerix.electricity.blockentity.GridBlockEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

/** Right-click a grid block to read volts, amps, power and losses. */
public class MultimeterItem extends Item {
    public MultimeterItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        if (!level.isClientSide) {
            Player player = ctx.getPlayer();
            if (player != null) {
                BlockEntity be = level.getBlockEntity(ctx.getClickedPos());
                if (be instanceof GridBlockEntity g) {
                    player.displayClientMessage(g.describe(), false);
                } else {
                    player.displayClientMessage(Component.literal("Not a grid component"), true);
                }
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
