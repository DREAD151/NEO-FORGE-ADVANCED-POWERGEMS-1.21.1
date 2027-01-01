package com.advancedpowergems;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTab {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AdvancedPowerGems.MOD_ID);

    public static void register(IEventBus bus) {
        TABS.register("advanced_powergems", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.advancedpowergems"))
                .icon(() -> new ItemStack(ModItems.AMETHYST_NETHERITE.get()))
                .displayItems((parameters, output) -> ModItems.ITEMS.getEntries()
                        .forEach(entry -> output.accept(entry.get())))
                .build());
        TABS.register(bus);
    }
}
