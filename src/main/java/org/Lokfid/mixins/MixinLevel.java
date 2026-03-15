package org.Lokfid.mixins;

import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import org.Lokfid.WeatherModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static org.rusherhack.client.api.Globals.mc;

//This is some of the worst code I've ever written, but it works
@Mixin(Level.class)
public class MixinLevel {

    @Shadow
    protected float oRainLevel;

    @Shadow
    protected float rainLevel;

    @Inject(method = "getRainLevel", at = @At("HEAD"), cancellable = true)
    private void getRainLevelHook(float delta, CallbackInfoReturnable<Float> cir) {
        if (mc.level == null || mc.player == null) return;

        if (WeatherModule.INSTANCE.isToggled()) {
            if (WeatherModule.INSTANCE.prev == -1) WeatherModule.INSTANCE.prev = Mth.lerp(delta, this.oRainLevel, this.rainLevel);
            if (WeatherModule.INSTANCE.mode.getValue() == WeatherModule.Weather.Clear) { cir.setReturnValue(0.0f); }
            if (WeatherModule.INSTANCE.mode.getValue() == WeatherModule.Weather.Rain) cir.setReturnValue(WeatherModule.INSTANCE.gradient.getValue());
        } else if (WeatherModule.INSTANCE.prev == -2) { cir.setReturnValue(Mth.lerp(delta, this.oRainLevel, this.rainLevel)); }
        else {
            cir.setReturnValue(Mth.lerp(delta, this.oRainLevel, this.rainLevel));
            WeatherModule.INSTANCE.prev = -2;
        }
    }
}
