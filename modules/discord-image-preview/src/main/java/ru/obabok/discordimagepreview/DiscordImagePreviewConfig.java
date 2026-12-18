package ru.obabok.discordimagepreview;

import ru.obabok.oui.config.OConfigInstance;
import ru.obabok.oui.config.annotation.ConfigValue;
import ru.obabok.oui.config.annotation.Module;

public class DiscordImagePreviewConfig implements OConfigInstance {

	@Module
	public DiscordImagePreviewModule DiscordImagePreview = new DiscordImagePreviewModule();

	public static class DiscordImagePreviewModule {
		@ConfigValue
		public boolean enabled = false;

		// максимальный размер превью в пикселях (по большей стороне изображения)
		@ConfigValue
		public int maxPreviewSize = 64;

		// проигрывать анимацию гифок (иначе показывается первый кадр)
		@ConfigValue
		public boolean animateGifs = true;
	}
}
