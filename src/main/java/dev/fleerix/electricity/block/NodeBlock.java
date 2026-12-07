package dev.fleerix.electricity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

/** A simple cube block that owns a grid block entity. */
public class NodeBlock extends Block implements EntityBlock {
    private final Supplier<? extends BlockEntityType<?>> beType;

    public NodeBlock(Properties props, Supplier<? extends BlockEntityType<?>> beType) {
        super(props);
        this.beType = beType;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return beType.get().create(pos, state);
    }
}
