package ru.obabok.disablexmaschest.mixin;

import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.util.SpecialDates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.obabok.disablexmaschest.DisableXmasChestModuleInit;

@Mixin(ChestRenderer.class)
public class ChestRendererMixin {
    @Redirect(method = "xmasTextures", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/SpecialDates;isExtendedChristmas()Z"))
    private static boolean disableXmasTextures(){
        return !DisableXmasChestModuleInit.config.DisableXmasChest.disableXmasChestTexture && SpecialDates.isExtendedChristmas();
    }

}
