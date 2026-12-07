package dev.fleerix.electricity.block;

import dev.fleerix.electricity.grid.CableType;
import dev.fleerix.electricity.registry.ModBlockEntities;

public class CableBlock extends NodeBlock {
    public final CableType type;

    public CableBlock(CableType type, Properties props) {
        super(props, ModBlockEntities.CABLE);
        this.type = type;
    }
}
