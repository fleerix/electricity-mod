package dev.fleerix.electricity;

import dev.fleerix.electricity.grid.GridEvents;
import dev.fleerix.electricity.registry.ModBlockEntities;
import dev.fleerix.electricity.registry.ModBlocks;
import dev.fleerix.electricity.registry.ModItems;
import dev.fleerix.electricity.registry.ModTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(FleerixElectricity.MODID)
public class FleerixElectricity {
    public static final String MODID = "fleerix_electricity";

    public FleerixElectricity(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.TYPES.register(modBus);
        ModTabs.TABS.register(modBus);

        NeoForge.EVENT_BUS.addListener(GridEvents::onLevelTick);
        NeoForge.EVENT_BUS.addListener(GridEvents::onServerStopped);
    }
}
