package com.aizistral.enigmaticlegacy.mixin;

import net.minecraft.potion.Potion;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes {@code Potion#isBadEffect} as a field read.
 * <p>
 * 1.7.10 marks the {@code isBadEffect()} <i>method</i> as {@code @SideOnly(Side.CLIENT)}, since
 * vanilla itself only consults it while drawing the potion HUD - it is stripped from the dedicated
 * server jar and calling it there throws {@code NoSuchMethodError}. The backing field is common, so
 * reading it directly is safe on both sides. Use {@code PotionEffects#isBeneficial} rather than
 * casting to this interface directly.
 */
@Mixin(Potion.class)
public interface MixinPotionAccessor {

    @Accessor("isBadEffect")
    boolean enigmaticlegacy$isBadEffect();

}
