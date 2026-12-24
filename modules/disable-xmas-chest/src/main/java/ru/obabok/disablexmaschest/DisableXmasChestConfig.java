package ru.obabok.disablexmaschest;

import ru.obabok.oui.config.OConfigInstance;
import ru.obabok.oui.config.annotation.ConfigValue;
import ru.obabok.oui.config.annotation.Module;

public class DisableXmasChestConfig implements OConfigInstance {

	@Module
	public DisableXmasChestModule DisableXmasChest = new DisableXmasChestModule();

	public static class DisableXmasChestModule {
		@ConfigValue
		public boolean disableXmasChestTexture = false;
	}
}
