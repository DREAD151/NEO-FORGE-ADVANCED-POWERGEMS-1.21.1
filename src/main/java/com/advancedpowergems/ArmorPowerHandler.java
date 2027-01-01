package com.advancedpowergems;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/** Applies the armor-set powers on the logical server, based on the number of matching pieces worn. */
@EventBusSubscriber(modid = AdvancedPowerGems.MOD_ID)
public final class ArmorPowerHandler {
    private ArmorPowerHandler() {}

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide || player.tickCount % 40 != 0) return;

        apply(player, "amethyst", MobEffects.DAMAGE_BOOST, MobEffects.NIGHT_VISION, 6);
        apply(player, "topaz", MobEffects.MOVEMENT_SPEED, MobEffects.DOLPHINS_GRACE, 6);
        apply(player, "citrine", MobEffects.FIRE_RESISTANCE, null, 5);
        apply(player, "peridot", MobEffects.DIG_SPEED, null, 5);
        apply(player, "sapphire", MobEffects.DAMAGE_RESISTANCE, null, 5);
        apply(player, "aquamarine", MobEffects.JUMP, null, 5);
        apply(player, "tourmaline", MobEffects.REGENERATION, MobEffects.HERO_OF_THE_VILLAGE, 5);
        apply(player, "lapis_lazuli", MobEffects.WATER_BREATHING, MobEffects.CONDUIT_POWER, 5);
    }

    private static void apply(Player player, String gem, Holder<MobEffect> primary, Holder<MobEffect> secondary, int maxLevel) {
        int pieces = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = player.getItemBySlot(slot);
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (id != null && id.getNamespace().equals(AdvancedPowerGems.MOD_ID)
                    && id.getPath().startsWith(gem + "_amplified_")) pieces++;
        }
        if (pieces == 0) return;
        // Max-V effects progress II, III, IV, V; max-VI effects progress III, IV, V, VI.
        int amplifier = (maxLevel == 5 ? 1 : 2) + pieces - 1;
        player.addEffect(new MobEffectInstance(primary, 100, amplifier, true, false, true));
        if (secondary != null) player.addEffect(new MobEffectInstance(secondary, 100, amplifier, true, false, true));
    }
}
