package com.advancedpowergems;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.EnumMap;
import java.util.List;

public final class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, AdvancedPowerGems.MOD_ID);
    private static Holder<ArmorMaterial> make(String name) {
        EnumMap<ArmorItem.Type,Integer> defense = Util.make(new EnumMap<>(ArmorItem.Type.class), m -> {
            m.put(ArmorItem.Type.HELMET,5); m.put(ArmorItem.Type.CHESTPLATE,10); m.put(ArmorItem.Type.LEGGINGS,8); m.put(ArmorItem.Type.BOOTS,5);
        });
        return MATERIALS.register(name, () -> new ArmorMaterial(defense, 18, SoundEvents.ARMOR_EQUIP_NETHERITE,
                () -> Ingredient.of(Items.NETHERITE_INGOT), List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(AdvancedPowerGems.MOD_ID,name))), 4.5f, 0.2f));
    }
    public static final Holder<ArmorMaterial> AMETHYST=make("amethyst_amplified"), TOPAZ=make("topaz_amplified"), CITRINE=make("citrine_amplified"), PERIDOT=make("peridot_amplified"), SAPPHIRE=make("sapphire_amplified"), AQUAMARINE=make("aquamarine_amplified"), TOURMALINE=make("tourmaline_amplified"), LAPIS=make("lapis_lazuli_amplified");
    public static void register(IEventBus bus) { MATERIALS.register(bus); }
}
