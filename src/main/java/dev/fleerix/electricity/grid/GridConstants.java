package dev.fleerix.electricity.grid;

public final class GridConstants {
    private GridConstants() {}

    public static final double SQRT3 = Math.sqrt(3.0);
    /** Real-world length represented by one block. Raise it to make line losses bigger. */
    public static final double METERS_PER_BLOCK = 25.0;
    /** Low-voltage network nominal line-to-line voltage (V). */
    public static final double NOMINAL_VOLTAGE_V = 400.0;
    /** The grid is solved once every this many ticks (20 ticks = 1 s). */
    public static final int SOLVE_INTERVAL_TICKS = 10;
    /** Solves a cable may stay above ampacity before it burns out (10 solves = 5 s). */
    public static final int OVERLOAD_SOLVES_TO_BURN = 10;
}
