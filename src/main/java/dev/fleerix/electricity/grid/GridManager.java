package dev.fleerix.electricity.grid;

import dev.fleerix.electricity.blockentity.GridBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Holds every grid node of one dimension and solves them.
 *
 * Model: balanced three-phase system reduced to a single-phase equivalent.
 *  - generators are fixed-voltage roots
 *  - cables have series resistance (R per phase)
 *  - loads are constant-power at unity power factor
 * Networks are found by flood fill from the generators over adjacent nodes, which gives a
 * spanning tree (loops are ignored for now). A forward/backward sweep then finds the
 * currents and voltages.
 */
public final class GridManager {
    private static final Map<ResourceKey<Level>, GridManager> MANAGERS = new HashMap<>();

    public static GridManager get(ServerLevel level) {
        return MANAGERS.computeIfAbsent(level.dimension(), k -> new GridManager());
    }

    public static GridManager peek(ServerLevel level) {
        return MANAGERS.get(level.dimension());
    }

    public static void clearAll() {
        MANAGERS.clear();
    }

    private final Map<BlockPos, GridBlockEntity> nodes = new HashMap<>();

    public void add(GridBlockEntity be) {
        nodes.put(be.getBlockPos().immutable(), be);
    }

    public void remove(BlockPos pos) {
        nodes.remove(pos);
    }

    public void solve() {
        if (nodes.isEmpty()) return;

        for (GridBlockEntity n : nodes.values()) n.resetSolution();

        // 1. spanning tree by BFS from all sources
        Map<GridBlockEntity, GridBlockEntity> parent = new HashMap<>();
        List<GridBlockEntity> order = new ArrayList<>();
        Set<BlockPos> visited = new HashSet<>();
        Deque<GridBlockEntity> queue = new ArrayDeque<>();

        for (GridBlockEntity n : nodes.values()) {
            if (n.isSource()) {
                visited.add(n.getBlockPos());
                order.add(n);
                queue.add(n);
            }
        }
        while (!queue.isEmpty()) {
            GridBlockEntity n = queue.poll();
            for (Direction d : Direction.values()) {
                BlockPos p = n.getBlockPos().relative(d);
                GridBlockEntity m = nodes.get(p);
                if (m != null && visited.add(p)) {
                    parent.put(m, n);
                    order.add(m);
                    queue.add(m);
                }
            }
        }

        // 2. initial voltages = source voltage
        for (GridBlockEntity n : order) {
            GridBlockEntity p = parent.get(n);
            n.voltageV = (p == null) ? n.sourceVoltageV() : p.voltageV;
        }

        // 3. forward/backward sweep (a few iterations because load current depends on voltage)
        for (int it = 0; it < 10; it++) {
            // own load current (line current = P / (sqrt3 * V))
            for (GridBlockEntity n : order) {
                double p = n.loadPowerW();
                n.currentA = (p > 0 && n.voltageV > 1.0) ? p / (GridConstants.SQRT3 * n.voltageV) : 0.0;
            }
            // accumulate children currents, leaves first
            for (int i = order.size() - 1; i >= 0; i--) {
                GridBlockEntity n = order.get(i);
                GridBlockEntity p = parent.get(n);
                if (p != null) p.currentA += n.currentA;
            }
            // voltage drop going outwards: line-to-line drop = sqrt3 * I * R
            for (GridBlockEntity n : order) {
                GridBlockEntity p = parent.get(n);
                if (p == null) {
                    n.voltageV = n.sourceVoltageV();
                } else {
                    double v = p.voltageV - GridConstants.SQRT3 * n.currentA * n.seriesResistanceOhm();
                    n.voltageV = Math.max(0.0, v);
                }
            }
        }

        // 4. results
        for (GridBlockEntity n : order) {
            n.energized = true;
            n.lossW = 3.0 * n.currentA * n.currentA * n.seriesResistanceOhm();
        }

        // 5. let nodes react (overload, burning...). Snapshot, because nodes may remove themselves.
        for (GridBlockEntity n : new ArrayList<>(nodes.values())) n.afterSolve();
    }
}
