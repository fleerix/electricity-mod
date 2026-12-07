package dev.fleerix.electricity.blockentity;

import dev.fleerix.electricity.grid.GridConstants;
import dev.fleerix.electricity.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

/** Test load: constant 10 kW at unity power factor. Machines will extend this idea. */
public class LoadBlockEntity extends GridBlockEntity {
    public static final double POWER_W = 10_000.0;

    public LoadBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.LOAD.get(), pos, state);
    }

    @Override
    public double loadPowerW() {
        return POWER_W;
    }

    @Override
    public Component describe() {
        if (!energized) return Component.literal("Load: not connected to a source");
        double pct = 100.0 * voltageV / GridConstants.NOMINAL_VOLTAGE_V;
        String warn = pct < 90.0 ? "  !! voltage sag" : "";
        return Component.literal(f("Load: %.1f V (%.1f%%) | %.1f A | %.1f kW%s",
                voltageV, pct, currentA, POWER_W / 1000.0, warn));
    }
}
