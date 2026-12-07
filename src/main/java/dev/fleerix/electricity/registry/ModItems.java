package dev.fleerix.electricity.registry;

import dev.fleerix.electricity.FleerixElectricity;
import dev.fleerix.electricity.item.MultimeterItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    private ModItems() {}

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FleerixElectricity.MODID);

    public static final DeferredItem<BlockItem> CABLE_6 = ITEMS.register("cable_copper_6",
            () -> new BlockItem(ModBlocks.CABLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CABLE_25 = ITEMS.register("cable_copper_25",
            () -> new BlockItem(ModBlocks.CABLE_25.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CABLE_95 = ITEMS.register("cable_copper_95",
            () -> new BlockItem(ModBlocks.CABLE_95.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GENERATOR = ITEMS.register("generator",
            () -> new BlockItem(ModBlocks.GENERATOR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LOAD = ITEMS.register("load",
            () -> new BlockItem(ModBlocks.LOAD.get(), new Item.Properties()));

    public static final DeferredItem<MultimeterItem> MULTIMETER = ITEMS.register("multimeter",
            () -> new MultimeterItem(new Item.Properties().stacksTo(1)));
}
