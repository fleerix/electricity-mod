package dev.fleerix.electricity.registry;

import dev.fleerix.electricity.FleerixElectricity;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModTabs {
    private ModTabs() {}

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FleerixElectricity.MODID);

    public static final Supplier<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.fleerix_electricity"))
                    .icon(() -> new ItemStack(ModItems.MULTIMETER.get()))
                    .displayItems((params, out) -> {
                        out.accept(ModItems.MULTIMETER.get());
                        out.accept(ModItems.GENERATOR.get());
                        out.accept(ModItems.LOAD.get());
                        out.accept(ModItems.CABLE_6.get());
                        out.accept(ModItems.CABLE_25.get());
                        out.accept(ModItems.CABLE_95.get());
                    })
                    .build());
}
