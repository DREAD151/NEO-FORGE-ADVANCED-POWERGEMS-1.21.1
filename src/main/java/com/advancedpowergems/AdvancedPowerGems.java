package com.advancedpowergems;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(AdvancedPowerGems.MOD_ID)
public final class AdvancedPowerGems {
    public static final String MOD_ID = "advancedpowergems";
    public AdvancedPowerGems(IEventBus bus, ModContainer container) {
        ModArmorMaterials.register(bus);
        ModItems.register(bus);
        ModCreativeTab.register(bus);
    }
}
