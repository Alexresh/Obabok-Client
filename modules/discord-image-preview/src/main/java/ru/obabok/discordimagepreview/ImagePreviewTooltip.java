package ru.obabok.discordimagepreview;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

public class ImagePreviewTooltip implements ClientTooltipComponent {
	private final DiscordImages.Preview preview;
	private final int maxSize;

	public ImagePreviewTooltip(DiscordImages.Preview preview, int maxSize) {
		this.preview = preview;
		this.maxSize = maxSize;
	}

	@Override
	public int getWidth(Font font) {
		return scale(preview.width());
	}

	@Override
	public int getHeight(Font font) {
		return scale(preview.height());
	}

	private int scale(int size) {
		int maxSide = Math.max(preview.width(), preview.height());
		if (maxSize <= 0 || maxSide <= maxSize) {
			return Math.max(1, size);
		}
		return Math.max(1, (int) Math.round(size * ((double) maxSize / maxSide)));
	}

	@Override
	public void extractImage(Font font, int x, int y, int w, int h, GuiGraphicsExtractor graphics) {
		int width = getWidth(font);
		int height = getHeight(font);
		graphics.blit(preview.texture().getTextureView(), preview.texture().getSampler(), x, y, x + width, y + height, 0f, 1f, 0f, 1f);
	}
}