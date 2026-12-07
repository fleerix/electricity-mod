package dev.fleerix.electricity.blockentity;

import dev.fleerix.electricity.block.CableBlock;
import dev.fleerix.electricity.grid.CableType;
import dev.fleerix.electricity.grid.GridConstants;
import dev.fleerix.electricity.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class CableBlockEntity extends GridBlockEntity {
    private int overloadSolves;

    public CableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CABLE.get(), pos, state);
    }

    public CableType cableType() {
        return getBlockState().getBlock() instanceof CableBlock c ? c.type : CableType.COPPER_6;
    }

    @Override
    public double seriesResistanceOhm() {
        return cableType().resistancePerBlock();
    }

    @Override
    public void afterSolve() {
        if (currentA > cableType().ampacityA) {
            overloadSolves++;
            if (overloadSolves >= GridConstants.OVERLOAD_SOLVES_TO_BURN && level instanceof ServerLevel sl) {
                sl.setBlockAndUpdate(worldPosition, Blocks.AIR.defaultBlockState());
                sl.sendParticles(ParticleTypes.LARGE_SMOKE,
                        worldPosition.getX() + 0.5, worldPosition.getY() + 0.5, worldPosition.getZ() + 0.5,
                        12, 0.3, 0.3, 0.3, 0.02);
                sl.playSound(null, worldPosition, SoundEvents.GENERIC_BURN, SoundSource.BLOCKS, 1f, 1f);
            }
        } else {
            overloadSolves = Math.max(0, overloadSolves - 1);
        }
    }

    @Override
    public Component describe() {
        CableType t = cableType();
        if (!energized) {
            return Component.literal(f("Cable %.0f mm2 Cu: not connected to a source", t.areaMm2));
        }
        double pct = 100.0 * currentA / t.ampacityA;
        String warn = pct > 100.0 ? "  !! OVERLOADED, will burn" : "";
        return Component.literal(f("Cable %.0f mm2 Cu: %.1f V | %.1f A (%.0f%% of %.0f A) | loss %.0f W%s",
                t.areaMm2, voltageV, currentA, pct, t.ampacityA, lossW, warn));
    }
}
