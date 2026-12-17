package ru.obabok.lightsections;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import ru.obabok.oui.config.OConfigInstance;
import ru.obabok.oui.config.annotation.ConfigValue;
import ru.obabok.oui.config.annotation.Module;

public class LightSectionsConfig implements OConfigInstance {

	@Module
	public LightSectionsModule LightSections = new LightSectionsModule();

	public static class LightSectionsModule {
		@ConfigValue
		public boolean enabled = false;

		@ConfigValue
		public int sectionRadius = 32;
	}
}
