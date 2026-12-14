package ru.obabok.dropall;

import net.fabricmc.api.ClientModInitializer;
import ru.obabok.oui.config.OConfig;
import ru.obabok.oui.config.Product;

public class DropAllModuleInit implements ClientModInitializer {
	public static DropAllConfig config;
	@Override
	public void onInitializeClient() {
		config = OConfig.register("DropAll", DropAllConfig.class, Product.ID + ".config.module");
	}
}
