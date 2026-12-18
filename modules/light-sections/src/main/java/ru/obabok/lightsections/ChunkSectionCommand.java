package ru.obabok.lightsections;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.lighting.LightEngine;
import ru.obabok.lightsections.mixin.LayerLightSectionStorageStatesAccessor;
import ru.obabok.lightsections.mixin.LevelLightEngineAccessor;
import ru.obabok.lightsections.mixin.LightEngineStorageAccessor;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

public final class ChunkSectionCommand {

    private ChunkSectionCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                Commands.literal("chunksection")
                        .then(Commands.literal("set")
                                .then(Commands.argument("layer", StringArgumentType.word())
                                        .then(Commands.literal("empty")
                                                .executes(ctx -> modify(ctx, true, 0)))
                                        .then(Commands.literal("neighbors")
                                                .then(Commands.argument("count", IntegerArgumentType.integer())
                                                        .executes(ctx -> modify(ctx, false, IntegerArgumentType.getInteger(ctx, "count")))))))));
    }

    private static int modify(CommandContext<CommandSourceStack> ctx, boolean toggleEmpty, int count) {
        CommandSourceStack source = ctx.getSource();
        String layerName = StringArgumentType.getString(ctx, "layer").toLowerCase(Locale.ROOT);
        LightLayer layer = switch (layerName) {
            case "sky" -> LightLayer.SKY;
            case "block" -> LightLayer.BLOCK;
            default -> null;
        };
        if (layer == null) {
            source.sendFailure(Component.literal("unknown layer: " + layerName + " (expected sky or block)"));
            return 0;
        }

        LevelLightEngine engine = source.getLevel().getChunkSource().getLightEngine();
        LightEngine<?, ?> lightEngine = layer == LightLayer.BLOCK
                ? ((LevelLightEngineAccessor) engine).getBlockEngine()
                : ((LevelLightEngineAccessor) engine).getSkyEngine();
        if (lightEngine == null) {
            source.sendFailure(Component.literal("layer " + layerName + " is disabled"));
            return 0;
        }

        LayerLightSectionStorage<?> storage = ((LightEngineStorageAccessor) lightEngine).getStorage();
        Long2ByteMap states = ((LayerLightSectionStorageStatesAccessor) storage).getSectionStates();

        BlockPos pos = BlockPos.containing(source.getPosition());
        long node = SectionPos.asLong(SectionPos.blockToSectionCoord(pos.getX()),
                SectionPos.blockToSectionCoord(pos.getY()),
                SectionPos.blockToSectionCoord(pos.getZ()));
        byte current = states.get(node); // отсутствующая запись -> 0
        byte next;
        if (toggleEmpty) {
            next = (current & 32) == 0 ? (byte) (current | 32) : (byte) (current & -33);
        } else {
            // сырые биты без проверок: намеренно портим счётчик, чтобы ванильный updateSectionStatus бросил IllegalArgumentException
            next = (byte) ((current & -32) | (count & 31));
        }
        states.put(node, next);

        ConcurrentHashMap<Long, Byte> shadow = LightSectionsModuleInit.shadowStates.get(layer);
        if (shadow != null) {
            if (next == 0) {
                shadow.remove(node);
            } else {
                shadow.put(node, next);
            }
        }

        source.sendSuccess(() -> Component.literal("section " + node + " (" + layerName + "): state=" + next), true);
        return 1;
    }
}