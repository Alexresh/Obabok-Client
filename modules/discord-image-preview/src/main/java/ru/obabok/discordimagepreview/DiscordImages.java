package ru.obabok.discordimagepreview;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.Util;

public final class DiscordImages {

	private static final Map<String, CompletableFuture<Optional<NativeImage>>> DOWNLOADS = new ConcurrentHashMap<>();
	private static final Map<String, Preview> PREVIEWS = new ConcurrentHashMap<>();

	private DiscordImages() {
	}

	public static boolean isDiscordImage(String url) {
		try {
			String host = URI.create(url).getHost();
			return host != null && host.contains("discord");
		} catch (IllegalArgumentException e) {
			return false;
		}
	}

	// создаёт текстуру на render-потоке при первом ready-превью; возвращает null, пока картинка скачивается
	public static Preview preview(String url) {
		Preview cached = PREVIEWS.get(url);
		if (cached != null) {
			return cached;
		}

		CompletableFuture<Optional<NativeImage>> download = DOWNLOADS.computeIfAbsent(url, DiscordImages::download);
		Optional<NativeImage> image = download.getNow(null);
		if (image == null || image.isEmpty()) {
			if (image != null) {
				DOWNLOADS.remove(url); // неудачная загрузка — повторить при следующем наведении
			}
			return null;
		}

		DynamicTexture texture = new DynamicTexture(() -> "discord-image-preview", image.get());
		Preview preview = new Preview(texture, image.get().getWidth(), image.get().getHeight());
		PREVIEWS.put(url, preview);
		return preview;
	}

	private static CompletableFuture<Optional<NativeImage>> download(String url) {
		return CompletableFuture.supplyAsync(() -> {
			try {
				HttpURLConnection connection = (HttpURLConnection) URI.create(url).toURL().openConnection();
				connection.setConnectTimeout(5000);
				connection.setReadTimeout(15000);
				try (InputStream stream = connection.getInputStream()) {
					return Optional.of(NativeImage.read(stream));
				}
			} catch (Exception e) {
				return Optional.empty();
			}
		}, Util.nonCriticalIoPool().forName("discord-images"));
	}

	public record Preview(DynamicTexture texture, int width, int height) {
	}
}