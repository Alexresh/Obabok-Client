package ru.obabok.discordimagepreview.mixin;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ActiveTextCollector;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.obabok.discordimagepreview.DiscordImagePreviewModuleInit;
import ru.obabok.discordimagepreview.DiscordImages;
import ru.obabok.discordimagepreview.ImagePreviewTooltip;

@Environment(EnvType.CLIENT)
@Mixin(ChatScreen.class)
public abstract class ChatScreenImagePreviewMixin {

	@Shadow private ChatComponent.DisplayMode displayMode;

	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void discordImagePreviewOnHover(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
		if (!DiscordImagePreviewModuleInit.config.DiscordImagePreview.enabled) return;
		Minecraft minecraft = Minecraft.getInstance();

		int screenHeight = minecraft.getWindow().getGuiScaledHeight();
		ActiveTextCollector.ClickableStyleFinder finder = new ActiveTextCollector.ClickableStyleFinder(minecraft.font, mouseX, mouseY);
		minecraft.gui.hud.getChat().captureClickableText(finder, screenHeight, minecraft.gui.hud.getGuiTicks(), displayMode);

		Style clicked = finder.result();
		if (clicked == null || !(clicked.getClickEvent() instanceof ClickEvent.OpenUrl openUrl)) {
			return;
		}

		String url = openUrl.uri().toString();
		if (!DiscordImages.isDiscordImage(url)) {
			return;
		}

		DiscordImages.Preview preview = DiscordImages.preview(url);
		if (preview == null) {
			return; // картинка ещё скачивается — ничего не рисуем
		}

		ImagePreviewTooltip tooltip = new ImagePreviewTooltip(preview, DiscordImagePreviewModuleInit.config.DiscordImagePreview.maxPreviewSize);
		graphics.tooltip(minecraft.font, List.of(tooltip), mouseX, mouseY - tooltip.getHeight(minecraft.font) - 10, DefaultTooltipPositioner.INSTANCE, null, false);
	}
}