package dev.fleerix.electricity.grid;

import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

public final class GridEvents {
    private GridEvents() {}

    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel level
                && level.getGameTime() % GridConstants.SOLVE_INTERVAL_TICKS == 0) {
            GridManager manager = GridManager.peek(level);
            if (manager != null) manager.solve();
        }
    }

    public static void onServerStopped(ServerStoppedEvent event) {
        GridManager.clearAll();
    }
}
