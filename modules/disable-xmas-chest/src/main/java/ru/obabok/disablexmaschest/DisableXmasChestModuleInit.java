package ru.obabok.disablexmaschest;

import net.fabricmc.api.ClientModInitializer;
import ru.obabok.oui.config.OConfig;
import ru.obabok.oui.config.Product;

public class DisableXmasChestModuleInit implements ClientModInitializer {
	public static DisableXmasChestConfig config;
	@Override
	public void onInitializeClient() {
		config = OConfig.register("DisableXmasChest", DisableXmasChestConfig.class, Product.ID + ".config.module");
	}
}
