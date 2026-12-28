package ru.obabok.sculksimulator.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.obabok.sculksimulator.SculkSimulator;
import ru.obabok.sculksimulator.SculkSimulatorModuleInit;

@Mixin(MultiPlayerGameMode.class)
public class SculkSimulatorMixin {
	@Inject(method = "useItemOn", at = @At("HEAD"))
	private void onUseBlock(LocalPlayer player, InteractionHand hand, BlockHitResult blockHit, CallbackInfoReturnable<InteractionResult> cir) {
		if (!SculkSimulatorModuleInit.config.SculkSimulator.enabled) {
			return;
		}

		Minecraft minecraft = Minecraft.getInstance();
		ClientLevel level = minecraft.level;
		if (level == null || player == null) {
			return;
		}

		SculkSimulator.simulate(level, blockHit.getBlockPos());
	}
}