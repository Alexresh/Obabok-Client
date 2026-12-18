package ru.obabok.discordimagepreview;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.Util;
import org.w3c.dom.Element;

public final class DiscordImages {

	private static final Map<String, CompletableFuture<List<RawFrame>>> DOWNLOADS = new ConcurrentHashMap<>();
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

	// создаёт текстуры на render-потоке при первом ready-превью; возвращает null, пока картинка скачивается
	public static Preview preview(String url) {
		Preview cached = PREVIEWS.get(url);
		if (cached != null) {
			return cached;
		}

		CompletableFuture<List<RawFrame>> download = DOWNLOADS.computeIfAbsent(url, DiscordImages::download);
		List<RawFrame> frames = download.getNow(null);
		if (frames == null || frames.isEmpty()) {
			if (frames != null) {
				DOWNLOADS.remove(url); // неудачная загрузка — повторить при следующем наведении
			}
			return null;
		}

		List<Frame> textures = new ArrayList<>(frames.size());
		for (RawFrame frame : frames) {
			textures.add(new Frame(new DynamicTexture(() -> "discord-image-preview", frame.image()), frame.durationMillis()));
		}
		RawFrame first = frames.getFirst();
		Preview preview = new Preview(textures, first.image().getWidth(), first.image().getHeight(), System.currentTimeMillis());
		PREVIEWS.put(url, preview);
		return preview;
	}

	private static CompletableFuture<List<RawFrame>> download(String url) {
		return CompletableFuture.supplyAsync(() -> {
			try {
				HttpURLConnection connection = (HttpURLConnection) URI.create(url).toURL().openConnection();
				connection.setConnectTimeout(5000);
				connection.setReadTimeout(15000);
				byte[] bytes;
				try (InputStream stream = connection.getInputStream()) {
					bytes = stream.readAllBytes();
				}

				if (isGif(bytes)) {
					return decodeGif(bytes);
				}
				return List.of(new RawFrame(NativeImage.read(bytes), 0)); // PNG/JPEG через STB, анимации нет
			} catch (Exception e) {
				return List.of();
			}
		}, Util.nonCriticalIoPool().forName("discord-images"));
	}

	private static boolean isGif(byte[] bytes) {
		return bytes.length >= 3 && bytes[0] == 'G' && bytes[1] == 'I' && bytes[2] == 'F';
	}

	// ImageIO умеет раскладывать гифку на кадры (getImageReaders/getNumImages/read по индексам)
	private static List<RawFrame> decodeGif(byte[] bytes) throws Exception {
		ImageInputStream input = ImageIO.createImageInputStream(new ByteArrayInputStream(bytes));
		var readers = ImageIO.getImageReaders(input);
		if (!readers.hasNext()) {
			return List.of();
		}
		ImageReader reader = readers.next();
		reader.setInput(input);

		List<RawFrame> frames = new ArrayList<>();
		for (int i = 0; ; i++) {
			BufferedImage image;
			try {
				image = reader.read(i);
			} catch (IndexOutOfBoundsException e) {
				break; // кадров больше нет
			}
			frames.add(new RawFrame(toNativeImage(image), frameDuration(reader, i)));
		}
		return frames;
	}

	private static long frameDuration(ImageReader reader, int index) {
		try {
			Element tree = (Element) reader.getImageMetadata(index).getAsTree("javax_imageio_gif_image_1.0");
			Element control = (Element) tree.getElementsByTagName("GraphicControlExtension").item(0);
			if (control != null) {
				long delay = Long.parseLong(control.getAttribute("delayTime")); // в сотых долях секунды
				if (delay > 0) {
					return delay * 10;
				}
			}
		} catch (Exception ignored) {
			// метаданные могут отсутствовать — тогда дефолтный тайминг
		}
		return 100; // ~10 fps, если задержка в гифке не указана
	}

	private static NativeImage toNativeImage(BufferedImage image) {
		NativeImage nativeImage = new NativeImage(image.getWidth(), image.getHeight(), true);
		for (int y = 0; y < image.getHeight(); y++) {
			for (int x = 0; x < image.getWidth(); x++) {
				nativeImage.setPixel(x, y, image.getRGB(x, y)); // getRGB отдаёт ARGB — как раз формат setPixel
			}
		}
		return nativeImage;
	}

	public record RawFrame(NativeImage image, long durationMillis) {
	}

	public record Frame(DynamicTexture texture, long durationMillis) {
	}

	public record Preview(List<Frame> frames, int width, int height, long startedAt) {
	}
}