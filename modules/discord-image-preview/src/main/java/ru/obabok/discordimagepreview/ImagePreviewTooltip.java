package ru.obabok.discordimagepreview;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.jspecify.annotations.NonNull;

public class ImagePreviewTooltip implements ClientTooltipComponent {
	private final DiscordImages.Preview preview;
	private final int maxSize;

	public ImagePreviewTooltip(DiscordImages.Preview preview, int maxSize) {
		this.preview = preview;
		this.maxSize = maxSize;
	}

	@Override
	public int getWidth(@NonNull Font font) {
		return scale(preview.width());
	}

	@Override
	public int getHeight(@NonNull Font font) {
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
	public void extractImage(@NonNull Font font, int x, int y, int w, int h, GuiGraphicsExtractor graphics) {
		int width = getWidth(font);
		int height = getHeight(font);
		DiscordImages.Frame frame = currentFrame();
		graphics.blit(frame.texture().getTextureView(), frame.texture().getSampler(), x, y, x + width, y + height, 0f, 1f, 0f, 1f);
	}

	// выбирает кадр по прошедшему времени; анимация зациклена (elapsed %= total)
	private DiscordImages.Frame currentFrame() {
		List<DiscordImages.Frame> frames = preview.frames();
		if (!DiscordImagePreviewModuleInit.config.DiscordImagePreview.animateGifs || frames.size() <= 1) {
			return frames.getFirst(); // первый кадр, если анимация выключена или кадров один
		}

		long total = 0;
		for (DiscordImages.Frame frame : frames) {
			total += frame.durationMillis();
		}
		if (total <= 0) {
			return frames.getFirst();
		}

		long elapsed = (System.currentTimeMillis() - preview.startedAt()) % total;
		for (int i = 0; i < frames.size(); i++) {
			DiscordImages.Frame frame = frames.get(i);
			if (elapsed < frame.durationMillis()) {
				return frame;
			}
			elapsed -= frame.durationMillis();
		}
		return frames.getLast(); // недостижимо: сумма длительностей равна total
	}
}