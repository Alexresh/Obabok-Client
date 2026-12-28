package ru.obabok.sculksimulator;

import ru.obabok.oui.config.OConfigInstance;
import ru.obabok.oui.config.annotation.ConfigValue;
import ru.obabok.oui.config.annotation.Module;

public class SculkSimulatorConfig implements OConfigInstance {

	@Module
	public SculkSimulatorModule SculkSimulator = new SculkSimulatorModule();

	public static class SculkSimulatorModule {
		@ConfigValue
		public boolean enabled = true;

		/** Сколько тиков рисуется стрелка после активации. */
		@ConfigValue
		public int arrowTicks = 100;

		/** Сколько блоков сигнал проходит за тик (в ванаилле — 1 блок/тик). Больше — быстрее бежит волна. */
		@ConfigValue
		public int speed = 4;

		/** Не ждать propagation — рисовать все стрелки сразу при клике, без анимации волны. */
		@ConfigValue
		public boolean instant = false;
	}
}
