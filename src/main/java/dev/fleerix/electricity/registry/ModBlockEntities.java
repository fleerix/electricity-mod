package dev.fleerix.electricity.registry;

import dev.fleerix.electricity.FleerixElectricity;
import dev.fleerix.electricity.blockentity.CableBlockEntity;
import dev.fleerix.electricity.blockentity.GeneratorBlockEntity;
import dev.fleerix.electricity.blockentity.LoadBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModBlockEntities {
    private ModBlockEntities() {}

    public static final DeferredRegister<BlockEntityType<?>> TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FleerixElectricity.MODID);

    public static final Supplier<BlockEntityType<CableBlockEntity>> CABLE = TYPES.register("cable",
            () -> BlockEntityType.Builder.of(CableBlockEntity::new,
                    ModBlocks.CABLE_6.get(), ModBlocks.CABLE_25.get(), ModBlocks.CABLE_95.get()).build(null));

    public static final Supplier<BlockEntityType<GeneratorBlockEntity>> GENERATOR = TYPES.register("generator",
            () -> BlockEntityType.Builder.of(GeneratorBlockEntity::new, ModBlocks.GENERATOR.get()).build(null));

    public static final Supplier<BlockEntityType<LoadBlockEntity>> LOAD = TYPES.register("load",
            () -> BlockEntityType.Builder.of(LoadBlockEntity::new, ModBlocks.LOAD.get()).build(null));
}
