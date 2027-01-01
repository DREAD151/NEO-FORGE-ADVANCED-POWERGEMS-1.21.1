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

/** Applies the armor powers supplied by Advanced PowerGems. */
@EventBusSubscriber(modid = AdvancedPowerGems.MOD_ID)
public final class ArmorPowerHandler {
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };
    private ArmorPowerHandler() {}

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide || player.tickCount % 20 != 0) return;

        apply(player, "amethyst", MobEffects.DAMAGE_BOOST, MobEffects.NIGHT_VISION, 6);
        apply(player, "topaz", MobEffects.MOVEMENT_SPEED, MobEffects.DOLPHINS_GRACE, 6);
        apply(player, "citrine", MobEffects.FIRE_RESISTANCE, null, 5);
        apply(player, "peridot", MobEffects.DIG_SPEED, null, 5);
        apply(player, "sapphire", MobEffects.DAMAGE_RESISTANCE, null, 5);
        apply(player, "aquamarine", MobEffects.JUMP, null, 5);
        // Tourmaline Amplified keeps its own Regeneration progression and Hero
        // of the Village. No resurrection handler is registered in this version.
        apply(player, "tourmaline", MobEffects.REGENERATION, MobEffects.HERO_OF_THE_VILLAGE, 5);
        apply(player, "lapis_lazuli", MobEffects.WATER_BREATHING, MobEffects.CONDUIT_POWER, 5);

    }

    private static int countPieces(Player player, String gem) {
        int pieces = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = player.getItemBySlot(slot);
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (id != null && id.getNamespace().equals(AdvancedPowerGems.MOD_ID)
                    && id.getPath().startsWith(gem + "_amplified_")) pieces++;
        }
        return pieces;
    }

    private static void apply(Player player, String gem, Holder<MobEffect> primary,
                              Holder<MobEffect> secondary, int maxLevel) {
        int pieces = countPieces(player, gem);
        // Never remove an effect when this addon has no matching armor equipped.
        // Mob effects are shared by effect type, so removeEffect() would also erase
        // the same effect supplied by Power Gems, vanilla, or another mod.
        // Simply stop refreshing it; the instance naturally expires on its own.
        if (pieces == 0) return;
        // Max-V effects progress II-V; max-VI effects progress III-VI.
        int amplifier = (maxLevel == 5 ? 1 : 2) + pieces - 1;
        player.addEffect(new MobEffectInstance(primary, 30, amplifier, true, false, true));
        if (secondary != null)
            player.addEffect(new MobEffectInstance(secondary, 30, amplifier, true, false, true));
    }

}
