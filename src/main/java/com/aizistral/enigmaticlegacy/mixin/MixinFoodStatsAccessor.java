package com.aizistral.enigmaticlegacy.mixin;

import net.minecraft.util.FoodStats;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the hunger and saturation fields so they can be written on a dedicated server.
 * <p>
 * 1.7.10 only ships setters for them as {@code @SideOnly(Side.CLIENT)} members
 * ({@code FoodStats#setFoodLevel} / {@code setFoodSaturationLevel}, kept around for the client to
 * mirror the values the server sends), so they are stripped out of the server jar and calling them
 * there throws {@code NoSuchMethodError}. The fields themselves are common, hence this accessor.
 * Use {@code SuperpositionHandler#setFoodStats} rather than casting to this interface directly.
 */
@Mixin(FoodStats.class)
public interface MixinFoodStatsAccessor {

    @Accessor("foodLevel")
    void enigmaticlegacy$setFoodLevel(int value);

    @Accessor("foodSaturationLevel")
    void enigmaticlegacy$setFoodSaturationLevel(float value);

}
