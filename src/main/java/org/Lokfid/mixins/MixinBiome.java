package org.Lokfid.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biome;
import org.Lokfid.WeatherModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public abstract class MixinBiome {

    @Shadow
    public abstract boolean coldEnoughToSnow(BlockPos blockPos, int i);

    @Shadow public abstract boolean hasPrecipitation();

    @Inject(method = "getPrecipitationAt", at = @At("HEAD"), cancellable = true)
    private void getPrecipitationAtHook(BlockPos blockPos, int i, CallbackInfoReturnable<Biome.Precipitation> cir) {
        if (!WeatherModule.INSTANCE.isToggled()) cir.setReturnValue(coldEnoughToSnow(blockPos, i) ? Biome.Precipitation.SNOW : Biome.Precipitation.RAIN);
        if (WeatherModule.INSTANCE.Snow) cir.setReturnValue(Biome.Precipitation.SNOW);

        else if (!hasPrecipitation()) cir.setReturnValue(WeatherModule.INSTANCE.hotBiomes.getValue() ? (WeatherModule.INSTANCE.Snow ? Biome.Precipitation.SNOW : Biome.Precipitation.RAIN) : Biome.Precipitation.NONE);

        else cir.setReturnValue(coldEnoughToSnow(blockPos, i) ? Biome.Precipitation.SNOW : Biome.Precipitation.RAIN);
    }

    @Inject(method = "hasPrecipitation", at = @At("HEAD"), cancellable = true)
    private void hasPrecipitationHook(CallbackInfoReturnable<Boolean> cir){
        if (WeatherModule.INSTANCE.isToggled() && WeatherModule.INSTANCE.hotBiomes.getValue()) cir.setReturnValue(true);
    }
}
