package ru.obabok.lightsections.mixin;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LayerLightSectionStorage.class)
public interface LayerLightSectionStorageStatesAccessor {

    @Accessor("sectionStates")
    Long2ByteMap getSectionStates();
}