package ru.obabok.lightsections;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.level.LightLayer;
import ru.obabok.oui.config.OConfig;
import ru.obabok.oui.config.Product;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LightSectionsModuleInit implements ModInitializer {
	public static LightSectionsConfig config;
	/** Тень sectionStates: обновляется миксином в putSectionState, читается из любого потока. */
	public static final Map<LightLayer, ConcurrentHashMap<Long, Byte>> shadowStates = new EnumMap<>(LightLayer.class);
	/** Состояния секций в радиусе от игрока по слоям света, ключ — нода секции (SectionPos.asLong). */
	public static Map<LightLayer, Map<Long, SectionLightState>> sectionLightStates = new EnumMap<>(LightLayer.class);

	public record SectionLightState(boolean hasData, int neighborCount) {
	}

	@Override
	public void onInitialize() {
		for (LightLayer layer : LightLayer.values()) {
			shadowStates.put(layer, new ConcurrentHashMap<>());
		}
		config = OConfig.register("LightSections", LightSectionsConfig.class, Product.ID + ".config.module");
		ChunkSectionCommand.register();
		Minecraft mc = Minecraft.getInstance();
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (mc.player != null && config.LightSections.enabled) {
				collectSectionStates(mc.player.blockPosition(), config.LightSections.sectionRadius);
			}
		});
		LevelRenderEvents.END_MAIN.register(context -> {
			if (mc.player == null || !config.LightSections.enabled) {
				return;
			}
			int color = 0xFFFFFFFF;
			Map<Long, SectionLightState> skyStates = sectionLightStates.get(LightLayer.SKY);
			Map<Long, SectionLightState> blockStates = sectionLightStates.get(LightLayer.BLOCK);
			if (skyStates == null) {
				return;
			}
			for (long node : skyStates.keySet()) {
				SectionPos sp = SectionPos.of(node);
				BlockPos pos = new BlockPos(
						sp.x() * SectionPos.SECTION_SIZE + 7,
						sp.y() * SectionPos.SECTION_SIZE + 7,
						sp.z() * SectionPos.SECTION_SIZE + 7);
				for (int row = 0; row < 2; row++) {
					LightLayer layer = row == 0 ? LightLayer.SKY : LightLayer.BLOCK;
					Map<Long, SectionLightState> states = row == 0 ? skyStates : blockStates;
					SectionLightState state = states != null ? states.get(node) : null;
					boolean hasData = state != null && state.hasData();
					int neighborCount = state != null ? state.neighborCount() : 0;
					String text = layer.name().toLowerCase(Locale.ROOT) + ": empty: " + (hasData ? 0 : 1) + ", neighbor: " + neighborCount;
					Gizmos.billboardTextOverBlock(text, pos, row * 2, color, 0.5f);
				}
			}
		});
	}

	public static void collectSectionStates(BlockPos center, int radiusBlocks) {
		// Радиус в блоках -> диапазон в секциях; ограничиваю 32 секциями (512 блоков), чтобы конфиг не убил тик
		int radius = Math.min(radiusBlocks / SectionPos.SECTION_SIZE, 32);
		int centerX = SectionPos.blockToSectionCoord(center.getX());
		int centerY = SectionPos.blockToSectionCoord(center.getY());
		int centerZ = SectionPos.blockToSectionCoord(center.getZ());

		Map<LightLayer, Map<Long, SectionLightState>> result = new EnumMap<>(LightLayer.class);
		for (LightLayer layer : LightLayer.values()) {
			ConcurrentHashMap<Long, Byte> mirror = shadowStates.get(layer);
			Map<Long, SectionLightState> layerResult = new HashMap<>();
			for (int dx = -radius; dx <= radius; dx++) {
				for (int dy = -radius; dy <= radius; dy++) {
					for (int dz = -radius; dz <= radius; dz++) {
						long node = SectionPos.asLong(centerX + dx, centerY + dy, centerZ + dz);
						Byte boxed = mirror.get(node); // отсутствующая запись -> 0
						byte state = boxed != null ? boxed : 0;
						layerResult.put(node, new SectionLightState((state & 32) != 0, state & 31));
					}
				}
			}
			result.put(layer, layerResult);
		}
		sectionLightStates = result;
	}
}