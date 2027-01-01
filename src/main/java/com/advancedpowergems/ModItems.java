package com.advancedpowergems;

import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.tags.BlockTags;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(AdvancedPowerGems.MOD_ID);
    private static DeferredItem<Item> gem(String id){ return ITEMS.register(id,()->new Item(new Item.Properties())); }
    public static final DeferredItem<Item> AMETHYST_GEM=gem("amethyst_amplified_gem"), TOPAZ_GEM=gem("topaz_amplified_gem"), CITRINE_GEM=gem("citrine_amplified_gem"), PERIDOT_GEM=gem("peridot_amplified_gem"), SAPPHIRE_GEM=gem("sapphire_amplified_gem"), AQUAMARINE_GEM=gem("aquamarine_amplified_gem"), TOURMALINE_GEM=gem("tourmaline_amplified_gem"), LAPIS_GEM=gem("lapis_lazuli_amplified_gem");
    private static final Tier TIER=new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,4500,12.0f,4.0f,20,()->Ingredient.of(Items.NETHERITE_INGOT));
    private static DeferredItem<SwordItem> sword(String id,int bonus, AmplifiedSwordItem.Power power){ return ITEMS.register(id,()->new AmplifiedSwordItem(TIER,bonus,power,new Item.Properties())); }
    public static final DeferredItem<SwordItem> AMETHYST_SWORD=sword("netherite_amethyst_amplified_sword",7,AmplifiedSwordItem.Power.WITHER), TOPAZ_SWORD=sword("netherite_topaz_amplified_sword",5,AmplifiedSwordItem.Power.PARALYSIS), CITRINE_SWORD=sword("netherite_citrine_amplified_sword",6,AmplifiedSwordItem.Power.FIRE), PERIDOT_SWORD=sword("netherite_peridot_amplified_sword",5,AmplifiedSwordItem.Power.POISON), SAPPHIRE_SWORD=sword("netherite_sapphire_amplified_sword",7,AmplifiedSwordItem.Power.WEAKNESS), AQUAMARINE_SWORD=sword("netherite_aquamarine_amplified_sword",6,AmplifiedSwordItem.Power.LAUNCH), TOURMALINE_SWORD=sword("netherite_tourmaline_amplified_sword",7,AmplifiedSwordItem.Power.LIFESTEAL), LAPIS_SWORD=sword("netherite_lapis_lazuli_amplified_sword",5,AmplifiedSwordItem.Power.DISORIENT);
    private static DeferredItem<ArmorItem> armor(String id, Supplier<net.minecraft.core.Holder<ArmorMaterial>> mat, ArmorItem.Type type){ return ITEMS.register(id,()->new ArmorItem(mat.get(),type,new Item.Properties().durability(type.getDurability(45)))); }
    private static void set(String gem, Supplier<net.minecraft.core.Holder<ArmorMaterial>> mat){
        armor(gem+"_amplified_helmet",mat,ArmorItem.Type.HELMET); armor(gem+"_amplified_chestplate",mat,ArmorItem.Type.CHESTPLATE); armor(gem+"_amplified_leggings",mat,ArmorItem.Type.LEGGINGS); armor(gem+"_amplified_boots",mat,ArmorItem.Type.BOOTS);
    }
    static { set("amethyst",()->ModArmorMaterials.AMETHYST); set("topaz",()->ModArmorMaterials.TOPAZ); set("citrine",()->ModArmorMaterials.CITRINE); set("peridot",()->ModArmorMaterials.PERIDOT); set("sapphire",()->ModArmorMaterials.SAPPHIRE); set("aquamarine",()->ModArmorMaterials.AQUAMARINE); set("tourmaline",()->ModArmorMaterials.TOURMALINE); set("lapis_lazuli",()->ModArmorMaterials.LAPIS); }

    // Advanced Netherite-style Power Gem tools and alloy ingots.
    private static DeferredItem<Item> alloy(String id){ return ITEMS.register(id,()->new Item(new Item.Properties())); }
    private static DeferredItem<PickaxeItem> pickaxe(String id){ return ITEMS.register(id,()->new PickaxeItem(TIER,new Item.Properties().attributes(PickaxeItem.createAttributes(TIER,1.0f,-2.8f)))); }
    private static DeferredItem<AxeItem> axe(String id){ return ITEMS.register(id,()->new AxeItem(TIER,new Item.Properties().attributes(AxeItem.createAttributes(TIER,5.0f,-3.0f)))); }
    private static DeferredItem<ShovelItem> shovel(String id){ return ITEMS.register(id,()->new ShovelItem(TIER,new Item.Properties().attributes(ShovelItem.createAttributes(TIER,1.5f,-3.0f)))); }
    private static DeferredItem<HoeItem> hoe(String id){ return ITEMS.register(id,()->new HoeItem(TIER,new Item.Properties().attributes(HoeItem.createAttributes(TIER,-4.0f,0.0f)))); }
    public static final DeferredItem<Item> AMETHYST_NETHERITE = alloy("netherite_amethyst_ingot");
    public static final DeferredItem<PickaxeItem> AMETHYST_PICKAXE = pickaxe("netherite_amethyst_pickaxe");
    public static final DeferredItem<AxeItem> AMETHYST_AXE = axe("netherite_amethyst_axe");
    public static final DeferredItem<ShovelItem> AMETHYST_SHOVEL = shovel("netherite_amethyst_shovel");
    public static final DeferredItem<HoeItem> AMETHYST_HOE = hoe("netherite_amethyst_hoe");
    public static final DeferredItem<Item> TOPAZ_NETHERITE = alloy("netherite_topaz_ingot");
    public static final DeferredItem<PickaxeItem> TOPAZ_PICKAXE = pickaxe("netherite_topaz_pickaxe");
    public static final DeferredItem<AxeItem> TOPAZ_AXE = axe("netherite_topaz_axe");
    public static final DeferredItem<ShovelItem> TOPAZ_SHOVEL = shovel("netherite_topaz_shovel");
    public static final DeferredItem<HoeItem> TOPAZ_HOE = hoe("netherite_topaz_hoe");
    public static final DeferredItem<Item> CITRINE_NETHERITE = alloy("netherite_citrine_ingot");
    public static final DeferredItem<PickaxeItem> CITRINE_PICKAXE = pickaxe("netherite_citrine_pickaxe");
    public static final DeferredItem<AxeItem> CITRINE_AXE = axe("netherite_citrine_axe");
    public static final DeferredItem<ShovelItem> CITRINE_SHOVEL = shovel("netherite_citrine_shovel");
    public static final DeferredItem<HoeItem> CITRINE_HOE = hoe("netherite_citrine_hoe");
    public static final DeferredItem<Item> PERIDOT_NETHERITE = alloy("netherite_peridot_ingot");
    public static final DeferredItem<PickaxeItem> PERIDOT_PICKAXE = pickaxe("netherite_peridot_pickaxe");
    public static final DeferredItem<AxeItem> PERIDOT_AXE = axe("netherite_peridot_axe");
    public static final DeferredItem<ShovelItem> PERIDOT_SHOVEL = shovel("netherite_peridot_shovel");
    public static final DeferredItem<HoeItem> PERIDOT_HOE = hoe("netherite_peridot_hoe");
    public static final DeferredItem<Item> SAPPHIRE_NETHERITE = alloy("netherite_sapphire_ingot");
    public static final DeferredItem<PickaxeItem> SAPPHIRE_PICKAXE = pickaxe("netherite_sapphire_pickaxe");
    public static final DeferredItem<AxeItem> SAPPHIRE_AXE = axe("netherite_sapphire_axe");
    public static final DeferredItem<ShovelItem> SAPPHIRE_SHOVEL = shovel("netherite_sapphire_shovel");
    public static final DeferredItem<HoeItem> SAPPHIRE_HOE = hoe("netherite_sapphire_hoe");
    public static final DeferredItem<Item> AQUAMARINE_NETHERITE = alloy("netherite_aquamarine_ingot");
    public static final DeferredItem<PickaxeItem> AQUAMARINE_PICKAXE = pickaxe("netherite_aquamarine_pickaxe");
    public static final DeferredItem<AxeItem> AQUAMARINE_AXE = axe("netherite_aquamarine_axe");
    public static final DeferredItem<ShovelItem> AQUAMARINE_SHOVEL = shovel("netherite_aquamarine_shovel");
    public static final DeferredItem<HoeItem> AQUAMARINE_HOE = hoe("netherite_aquamarine_hoe");
    public static final DeferredItem<Item> TOURMALINE_NETHERITE = alloy("netherite_tourmaline_ingot");
    public static final DeferredItem<PickaxeItem> TOURMALINE_PICKAXE = pickaxe("netherite_tourmaline_pickaxe");
    public static final DeferredItem<AxeItem> TOURMALINE_AXE = axe("netherite_tourmaline_axe");
    public static final DeferredItem<ShovelItem> TOURMALINE_SHOVEL = shovel("netherite_tourmaline_shovel");
    public static final DeferredItem<HoeItem> TOURMALINE_HOE = hoe("netherite_tourmaline_hoe");
    public static final DeferredItem<Item> LAPIS_LAZULI_NETHERITE = alloy("netherite_lapis_lazuli_ingot");
    public static final DeferredItem<PickaxeItem> LAPIS_LAZULI_PICKAXE = pickaxe("netherite_lapis_lazuli_pickaxe");
    public static final DeferredItem<AxeItem> LAPIS_LAZULI_AXE = axe("netherite_lapis_lazuli_axe");
    public static final DeferredItem<ShovelItem> LAPIS_LAZULI_SHOVEL = shovel("netherite_lapis_lazuli_shovel");
    public static final DeferredItem<HoeItem> LAPIS_LAZULI_HOE = hoe("netherite_lapis_lazuli_hoe");

    public static void register(IEventBus bus){ ITEMS.register(bus); }
}
