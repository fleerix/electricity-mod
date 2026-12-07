package dev.fleerix.electricity.grid;

/**
 * Copper conductor presets. Step 2 of the roadmap: move these into a datapack registry.
 */
public enum CableType {
    COPPER_6("copper_6", 6.0, 45.0),
    COPPER_25("copper_25", 25.0, 110.0),
    COPPER_95("copper_95", 95.0, 230.0);

    /** Resistivity of copper in ohm * mm^2 / m. */
    public static final double COPPER_RESISTIVITY = 0.0175;

    public final String id;
    public final double areaMm2;
    public final double ampacityA;

    CableType(String id, double areaMm2, double ampacityA) {
        this.id = id;
        this.areaMm2 = areaMm2;
        this.ampacityA = ampacityA;
    }

    /** R = rho * L / A for one block of cable (per phase, ohms). */
    public double resistancePerBlock() {
        return COPPER_RESISTIVITY * GridConstants.METERS_PER_BLOCK / areaMm2;
    }
}
