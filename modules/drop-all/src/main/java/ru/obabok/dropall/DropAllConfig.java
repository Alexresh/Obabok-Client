package ru.obabok.dropall;

import ru.obabok.oui.config.OConfigInstance;
import ru.obabok.oui.config.annotation.ConfigValue;
import ru.obabok.oui.config.annotation.Module;

public class DropAllConfig implements OConfigInstance {

	@Module
	public DropAllModule DropAll = new DropAllModule();

	public static class DropAllModule {
		@ConfigValue
		public boolean enabled = false;
	}
}
