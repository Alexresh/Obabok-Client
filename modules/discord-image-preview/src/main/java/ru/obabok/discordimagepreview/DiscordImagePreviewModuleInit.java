package ru.obabok.discordimagepreview;

import net.fabricmc.api.ClientModInitializer;
import ru.obabok.oui.config.OConfig;
import ru.obabok.oui.config.Product;

public class DiscordImagePreviewModuleInit implements ClientModInitializer {
	public static DiscordImagePreviewConfig config;
	@Override
	public void onInitializeClient() {
		config = OConfig.register("DiscordImagePreview", DiscordImagePreviewConfig.class, Product.ID + ".config.module");

		//https://cdn.discordapp.com/attachments/1232347763501568149/1583408863921578085/image.png?ex=6b2647eb&is=6b24f66b&hm=412f1231acc8209c2c950ee4f4cf0af9a88e5ba0cf76c41a91ad56de0fe0ca51&
		//[12:01:31] [Render thread/INFO]: [System] [CHAT] [Discord] <@Obabok> <attachment type=[image] name=[image.png]>
	}
}
