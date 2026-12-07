package dev.fleerix.electricity.registry;

import dev.fleerix.electricity.FleerixElectricity;
import dev.fleerix.electricity.block.CableBlock;
import dev.fleerix.electricity.block.NodeBlock;
import dev.fleerix.electricity.grid.CableType;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    private ModBlocks() {}

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FleerixElectricity.MODID);

    private static BlockBehaviour.Properties metal(MapColor color) {
        return BlockBehaviour.Properties.of().mapColor(color).strength(2.0f, 6.0f).sound(SoundType.METAL);
    }

    public static final DeferredBlock<CableBlock> CABLE_6 = BLOCKS.register("cable_copper_6",
            () -> new CableBlock(CableType.COPPER_6, metal(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<CableBlock> CABLE_25 = BLOCKS.register("cable_copper_25",
            () -> new CableBlock(CableType.COPPER_25, metal(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<CableBlock> CABLE_95 = BLOCKS.register("cable_copper_95",
            () -> new CableBlock(CableType.COPPER_95, metal(MapColor.COLOR_ORANGE)));

    public static final DeferredBlock<NodeBlock> GENERATOR = BLOCKS.register("generator",
            () -> new NodeBlock(metal(MapColor.COLOR_GREEN), ModBlockEntities.GENERATOR));
    public static final DeferredBlock<NodeBlock> LOAD = BLOCKS.register("load",
            () -> new NodeBlock(metal(MapColor.COLOR_BLUE), ModBlockEntities.LOAD));
}
