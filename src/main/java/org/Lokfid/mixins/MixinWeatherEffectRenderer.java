package org.Lokfid.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import org.Lokfid.WeatherModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static org.rusherhack.client.api.Globals.mc;

@Mixin(WeatherEffectRenderer.class)
public class MixinWeatherEffectRenderer {

    @WrapOperation(method = "collectColumnInstances", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getHeight(Lnet/minecraft/world/level/levelgen/Heightmap$Types;II)I"))
    private int collectColumnInstancesHook(Level instance, Heightmap.Types heightmapType, int x, int z, Operation<Integer> original) {
        if (mc.player != null && mc.level != null && WeatherModule.INSTANCE.isToggled() && WeatherModule.INSTANCE.withBlocksAbove.getValue()) {
            return instance.getMinY();
        }
        return instance.getHeight(heightmapType, x, z);
    }
}
