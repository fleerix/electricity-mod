package dev.fleerix.electricity.blockentity;

import dev.fleerix.electricity.grid.GridManager;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Locale;

/** Base class of everything connected to the grid. Block entities only describe themselves. */
public abstract class GridBlockEntity extends BlockEntity {
    // results written by GridManager (server side only)
    public double voltageV;   // line-to-line voltage at this node
    public double currentA;   // line current flowing through this node
    public double lossW;      // three-phase resistive loss in this node
    public boolean energized;

    protected GridBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /** Series resistance per phase in ohms (cables > 0, others 0). */
    public double seriesResistanceOhm() { return 0.0; }

    /** Constant power drawn at unity power factor in watts (loads only). */
    public double loadPowerW() { return 0.0; }

    /** Fixed line-to-line voltage if this node is a source, otherwise 0. */
    public double sourceVoltageV() { return 0.0; }

    public boolean isSource() { return sourceVoltageV() > 0.0; }

    public void resetSolution() {
        voltageV = 0.0;
        currentA = 0.0;
        lossW = 0.0;
        energized = false;
    }

    /** Called after each solve, on the server. */
    public void afterSolve() {}

    public abstract Component describe();

    public double apparentPowerVA() {
        return Math.sqrt(3.0) * voltageV * currentA;
    }

    protected static String f(String fmt, Object... args) {
        return String.format(Locale.ROOT, fmt, args);
    }

    // --- lifecycle: this is where grid mods usually get bugs ---

    @Override
    public void onLoad() {
        super.onLoad();
        if (level instanceof ServerLevel sl) GridManager.get(sl).add(this);
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        unregister();
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        unregister();
    }

    private void unregister() {
        if (level instanceof ServerLevel sl) {
            GridManager m = GridManager.peek(sl);
            if (m != null) m.remove(worldPosition);
        }
    }
}
