package ru.obabok.sculksimulator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipBlockStateContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CalibratedSculkSensorBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SculkSensorBlock;
import net.minecraft.world.level.block.entity.SculkSensorBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Симуляция активации скалк-сенсора: строит цепочку через аметисты-резонаторы, шерсть и частоты.
 * Стрелки рисуются от точки излучения (аметист, а при отсутствии аметистов — сам сенсор)
 * к сенсорам, которые услышали сигнал. Частота цепочки = частота активации кликнутого сенсора;
 * калиброванные сенсоры слышат её только если их компаратор настроен на эту частоту (или на 0).
 * Симуляция временная: каждый hop занимает расстояние/blocksPerTick тиков (в ванаилле 1 блок/тик, см. calculateTravelTimeInTicks),
 * а активированный сенсор игнорирует вибрации {@value #LOCKED_TICKS} тиков — фазы ACTIVE + COOLDOWN.
 */
public final class SculkSimulator {
	/** Стрелка симуляции: от блока-излучателя к сенсору, который его услышал; appearTick — тик появления стрелки. */
	public record Arrow(Vec3 from, Vec3 to, long appearTick) {
	}

	/** Все стрелки текущей симуляции. */
	public static List<Arrow> arrows = new ArrayList<>();

	/** Эмиттер (аметист или одиночный сенсор), который «выстрелит» сигналом в тик fireTick. */
	private record PendingEmitter(BlockPos pos, long fireTick) {
	}

	/** Активированный сенсор игнорирует вибрации столько тиков: фазы ACTIVE (30) и COOLDOWN (10) — как в SculkSensorBlock. */
	private static final int LOCKED_TICKS = SculkSensorBlock.ACTIVE_TICKS + SculkSensorBlock.COOLDOWN_TICKS;

	private SculkSimulator() {
	}

	/** Запускает симуляцию от блока {@code clicked}; невалидный блок — игнорирует. */
	public static void simulate(final Level level, final BlockPos clicked) {
		BlockState state = level.getBlockState(clicked);
		boolean sensor = state.is(Blocks.SCULK_SENSOR) || state.is(Blocks.CALIBRATED_SCULK_SENSOR);
		if (!sensor && !state.is(BlockTags.VIBRATION_RESONATORS)) {
			return;
		}

		arrows.clear();

		long startTick = level.getGameTime(); // T=0 — момент активации кликнутого сенсора
		boolean instant = SculkSimulatorModuleInit.config.SculkSimulator.instant; // мгновенный режим: все стрелки сразу, без ожидания волны
		int blocksPerTick = Math.max(1, SculkSimulatorModuleInit.config.SculkSimulator.speed); // сколько блоков сигнал проходит за тик (в ванаилле 1)
		double lockedTicks = (double) LOCKED_TICKS / blocksPerTick; // кулдаун тоже масштабируется скоростью — иначе при speed > 1 кольцо не успевает замыкаться
		int frequency = getActivationFrequency(level, clicked); // частота активации кликнутого сенсора
		Map<BlockPos, Long> lastActivation = new HashMap<>(); // Время последней активации каждого сенсора — для кулдаун-фильтра
		Set<BlockPos> queuedEmitters = new HashSet<>(); // дедупликация: аметист должен сканироваться только один раз
		ArrayDeque<PendingEmitter> emitters = new ArrayDeque<>();

		if (sensor) {
			lastActivation.put(clicked, startTick); // клик активирует сенсор в T=0 — от него стартует цепочка
			for (Direction direction : Direction.values()) {
				BlockPos neighbor = clicked.relative(direction);
				if (level.getBlockState(neighbor).is(BlockTags.VIBRATION_RESONATORS)) {
					if (queuedEmitters.add(neighbor)) {
						emitters.add(new PendingEmitter(neighbor, startTick)); // резонанс срабатывает сразу при активации
					}
				}
			}
			if (emitters.isEmpty()) {
				// Одиночный сенсор без аметистов — стрелки рисуем от него самого.
				emitters.add(new PendingEmitter(clicked, startTick));
			}
		} else {
			// Аметист сам резонирует — сигнал расходится от него.
			emitters.add(new PendingEmitter(clicked, startTick));
		}

		while (!emitters.isEmpty()) {
			PendingEmitter emitter = emitters.removeFirst();
			Vec3 from = Vec3.atCenterOf(emitter.pos());
			for (int dx = -16; dx <= 16; dx++) {
				for (int dy = -16; dy <= 16; dy++) {
					for (int dz = -16; dz <= 16; dz++) {
						BlockPos pos = emitter.pos().offset(dx, dy, dz);
						BlockState posState = level.getBlockState(pos);
						if (!(posState.is(Blocks.SCULK_SENSOR) || posState.is(Blocks.CALIBRATED_SCULK_SENSOR))) {
							continue;
						}

						int radius = posState.is(Blocks.CALIBRATED_SCULK_SENSOR) ? 16 : 8;
						long distSqr = (long) dx * dx + (long) dy * dy + (long) dz * dz;
						if (distSqr > (long) radius * radius) {
							continue;
						}

						long arrival = emitter.fireTick() + (long) (Math.sqrt(distSqr) / blocksPerTick); // сигнал идёт расстояние/blocksPerTick тиков

						Vec3 to = Vec3.atCenterOf(pos);
						if (isOccluded(level, from, to)) {
							continue; // шерсть глушит вибрацию — сенсор её не слышит
						}

						if (!hears(posState, level, pos, frequency)) {
							continue; // калибровка компаратора не совпала с частотой сигнала
						}

						Long activatedAt = lastActivation.get(pos); // когда сенсор слышал сигнал в последний раз (null — ещё не слышал)
						if (activatedAt != null && arrival - activatedAt < lockedTicks) {
							continue; // сенсор ещё в кулдауне после прошлой активации — услышать не может, стрелки нет
						}

						arrows.add(new Arrow(from, to, instant ? startTick : arrival)); // в мгновенном режиме стрелка появляется сразу

						lastActivation.put(pos, arrival); // сенсор активирован — фиксируем время для кулдаун-фильтра

						for (Direction direction : Direction.values()) {
							BlockPos neighbor = pos.relative(direction);
							if (level.getBlockState(neighbor).is(BlockTags.VIBRATION_RESONATORS) && queuedEmitters.add(neighbor)) {
								emitters.add(new PendingEmitter(neighbor, arrival)); // аметист резонирует при активации сенсора
							}
						}
					}
				}
			}
		}
	}

	/** Стартовая частота цепочки: у калиброванного сенсора — сигнал компаратора за ним (редстоун-блок настраивает частоту), иначе lastVibrationFrequency из BE. */
	private static int getActivationFrequency(final Level level, final BlockPos pos) {
		BlockState state = level.getBlockState(pos);
		if (state.is(Blocks.CALIBRATED_SCULK_SENSOR)) {
			return getComparatorSignal(level, pos, state);
		}
		return level.getBlockEntity(pos) instanceof SculkSensorBlockEntity sculk ? sculk.getLastVibrationFrequency() : 0;
	}

	/** Как в CalibratedSculkSensorBlockEntity: компаратор за сенсором настраивает частоту, которую он слышит (0 — любую). */
	private static boolean hears(final BlockState state, final Level level, final BlockPos pos, final int frequency) {
		if (!state.is(Blocks.CALIBRATED_SCULK_SENSOR)) {
			return true; // обычный сенсор слышит сигнал при любой частоте
		}

		int comparisonType = getComparatorSignal(level, pos, state);
		return comparisonType == 0 || comparisonType == frequency;
	}

	/** Сигнал за калиброванным сенсором: блок с обратной стороны FACING (getBackSignal). */
	private static int getComparatorSignal(final Level level, final BlockPos pos, final BlockState state) {
		Direction direction = state.getValue(CalibratedSculkSensorBlock.FACING).getOpposite();
		return level.getSignal(pos.relative(direction), direction);
	}

	/** Как в VibrationSystem: все 6 смещённых лучей должны попасть в шерсть, чтобы вибрация не услышалась. */
	private static boolean isOccluded(final Level level, final Vec3 origin, final Vec3 dest) {
		Vec3 from = new Vec3(Mth.floor(origin.x) + 0.5, Mth.floor(origin.y) + 0.5, Mth.floor(origin.z) + 0.5);
		Vec3 to = new Vec3(Mth.floor(dest.x) + 0.5, Mth.floor(dest.y) + 0.5, Mth.floor(dest.z) + 0.5);

		for (Direction direction : Direction.values()) {
			Vec3 nudgedSource = from.relative(direction, 1.0E-5F);
			if (level.isBlockInLine(new ClipBlockStateContext(nudgedSource, to, state -> state.is(BlockTags.OCCLUDES_VIBRATION_SIGNALS))).getType()
				!= HitResult.Type.BLOCK) {
				return false;
			}
		}

		return true;
	}
}