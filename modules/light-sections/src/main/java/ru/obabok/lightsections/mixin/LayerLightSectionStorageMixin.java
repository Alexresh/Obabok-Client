package ru.obabok.lightsections.mixin;

import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.obabok.lightsections.LightSectionsModuleInit;

@Mixin(LayerLightSectionStorage.class)
public abstract class LayerLightSectionStorageMixin {

    @Inject(method = "putSectionState", at = @At("HEAD"))
    private void oui$mirrorPutSectionState(final long sectionNode, final byte state, final CallbackInfo ci) {
        LightLayer layer = ((LayerLightSectionStorageLayerAccessor) (Object) this).getLayer();
        java.util.concurrent.ConcurrentHashMap<Long, Byte> mirror = LightSectionsModuleInit.shadowStates.get(layer);
        if (mirror != null) {
            if (state == 0) {
                mirror.remove(sectionNode);
            } else {
                mirror.put(sectionNode, state);
            }
        }
    }
}