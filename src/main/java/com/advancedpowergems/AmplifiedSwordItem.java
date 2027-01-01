package com.advancedpowergems;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

/** Amplified weapon with its own on-hit power. Normal vanilla enchantments remain supported. */
public final class AmplifiedSwordItem extends SwordItem {
    public enum Power { WITHER, PARALYSIS, FIRE, POISON, WEAKNESS, LAUNCH, LIFESTEAL, DISORIENT }
    private final Power power;
    public AmplifiedSwordItem(Tier tier, int damageBonus, Power power, Properties properties) {
        super(tier, properties.attributes(SwordItem.createAttributes(tier, damageBonus, -2.4f)));
        this.power = power;
    }
    @Override public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);
        if (attacker.level().isClientSide || !target.isAlive()) return result;
        if (attacker instanceof Player player && player.getCooldowns().isOnCooldown(this)) return result;
        switch (power) {
            case WITHER -> target.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1));
            case PARALYSIS -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 127));
            case FIRE -> target.igniteForSeconds(5);
            case POISON -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1));
            case WEAKNESS -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));
            case LAUNCH -> target.setDeltaMovement(target.getDeltaMovement().x, 1.15D, target.getDeltaMovement().z);
            case LIFESTEAL -> attacker.heal(4.0F);
            case DISORIENT -> {
                target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0));
                target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
            }
        }
        if (attacker instanceof Player player) player.getCooldowns().addCooldown(this, 8);
        return result;
    }
}
