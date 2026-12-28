package ru.obabok.sculksimulator;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import ru.obabok.o_client.client.util.LevelRender;
import ru.obabok.oui.config.OConfig;
import ru.obabok.oui.config.Product;

public class SculkSimulatorModuleInit implements ClientModInitializer {
	public static SculkSimulatorConfig config;
	@Override
	public void onInitializeClient() {
		config = OConfig.register("SculkSimulator", SculkSimulatorConfig.class, Product.ID + ".config.module");
		SculkSimulatorRenderListener renderListener = new SculkSimulatorRenderListener();
		LevelRender.addListener(renderListener);
		// Стрелочки рисуем в конце основного прохода уровня — именно там работает сборщик Gizmos.
		LevelRenderEvents.END_MAIN.register(context -> renderListener.render());
	}
}
