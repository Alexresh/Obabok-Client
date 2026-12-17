package ru.obabok.lightsections.mixin;

import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LayerLightSectionStorage.class)
public interface LayerLightSectionStorageLayerAccessor {

    @Accessor("layer")
    net.minecraft.world.level.LightLayer getLayer();
}