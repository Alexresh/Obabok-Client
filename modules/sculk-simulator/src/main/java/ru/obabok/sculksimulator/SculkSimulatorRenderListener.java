package ru.obabok.sculksimulator;

import net.minecraft.client.Minecraft;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.Mth;
import ru.obabok.o_client.client.model.LevelRenderListener;

public class SculkSimulatorRenderListener implements LevelRenderListener {
	@Override
	public void prepare(Minecraft minecraft) {

	}

	@Override
	public void render() {
		if (!SculkSimulatorModuleInit.config.SculkSimulator.enabled || SculkSimulator.arrows.isEmpty()) {
			return;
		}

		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level == null) {
			return;
		}

		long gameTime = minecraft.level.getGameTime();
		int durationTicks = Math.max(1, SculkSimulatorModuleInit.config.SculkSimulator.arrowTicks);
		boolean allFaded = true;

		for (SculkSimulator.Arrow arrow : SculkSimulator.arrows) {
			long age = gameTime - arrow.appearTick();
			if (age < 0) { // сигнал ещё не дошёл сюда — стрелка появится позже
				allFaded = false;
				continue;
			}

			float alpha = Mth.clamp(1.0F - (float) age / durationTicks, 0.0F, 1.0F);
			if (alpha <= 0.0F) { // отработала своё время — больше не рисуем
				continue;
			}

			allFaded = false;
			int color = ((int) (alpha * 255) << 24) | 0x000000FF;
			Gizmos.arrow(arrow.from(), arrow.to(), color);
		}

		if (allFaded) {
			SculkSimulator.arrows.clear(); // все стрелки отработали своё время
		}
	}
}