package dev.fleerix.electricity.blockentity;

import dev.fleerix.electricity.grid.GridConstants;
import dev.fleerix.electricity.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;

/** Test generator: fixed 400 V source, rated 100 kW. Real power plants come later. */
public class GeneratorBlockEntity extends GridBlockEntity {
    public static final double RATED_POWER_W = 100_000.0;

    public GeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.GENERATOR.get(), pos, state);
    }

    @Override
    public double sourceVoltageV() {
        return GridConstants.NOMINAL_VOLTAGE_V;
    }

    @Override
    public Component describe() {
        double p = apparentPowerVA();
        double pct = 100.0 * p / RATED_POWER_W;
        String warn = pct > 100.0 ? "  !! OVERLOADED" : "";
        return Component.literal(f("Generator: %.0f V | %.1f A | %.1f kW of %.0f kW (%.0f%%)%s",
                sourceVoltageV(), currentA, p / 1000.0, RATED_POWER_W / 1000.0, pct, warn));
    }
}
