
package br.luckyoneblock;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class LuckyOneBlock implements ModInitializer {

    public static final Logger LOG = LoggerFactory.getLogger("luckyoneblock");

    private static final Path CFG = FabricLoader.getInstance()
        .getConfigDir().resolve("luckyoneblock.json");

    private static List<LuckyEvent> events = List.of();

    private static BlockPos luckyPos;

    private static ResourceKey<Level> luckyDimension = Level.OVERWORLD;

    private static String blockId = "minecraft:yellow_stained_glass";

    @Override
    public void onInitialize() {

        loadConfig();

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            events = LuckyEvents.build();

            LOG.info("Lucky One Block: {} eventos carregados.", events.size());

            restoreLuckyBlock(server);
        });

        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {

            if (luckyPos == null || !pos.equals(luckyPos)) return true;

            if (!(level instanceof ServerLevel serverLevel)
                || !(player instanceof ServerPlayer serverPlayer)) return true;

            if (!serverLevel.dimension().equals(luckyDimension)) return true;

            serverLevel.levelEvent(2001, pos, Block.getId(state));

            trigger(serverLevel, serverPlayer, -1);

            return false;
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            if (luckyPos == null || server.getTickCount() % 20 != 0) return;

            restoreLuckyBlock(server);
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(
                Commands.literal("onelucky")
                    .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))

                    .then(Commands.literal("set").executes(context -> {

                        ServerPlayer player = context.getSource().getPlayerOrException();

                        ServerLevel level = (ServerLevel) player.level();

                        luckyPos = player.blockPosition().below();

                        luckyDimension = level.dimension();

                        level.setBlockAndUpdate(
                            luckyPos,
                            resolveBlock().defaultBlockState()
                        );

                        saveConfig();

                        context.getSource().sendSuccess(
                            () -> Component.literal(
                                "Lucky Block definido em "
                                    + luckyPos.toShortString()
                                    + " (" + luckyDimension.identifier() + ")"
                            ),
                            false
                        );

                        return 1;
                    }))

                    .then(Commands.literal("count").executes(context -> {

                        int count = events.size();

                        context.getSource().sendSuccess(
                            () -> Component.literal(
                                "Eventos carregados: " + count
                            ),
                            false
                        );

                        return count;
                    }))

                    .then(Commands.literal("test")
                        .then(Commands.argument("n", IntegerArgumentType.integer(1))
                            .executes(context -> {

                                ServerPlayer player =
                                    context.getSource().getPlayerOrException();

                                trigger(
                                    (ServerLevel) player.level(),
                                    player,
                                    IntegerArgumentType.getInteger(context, "n") - 1
                                );

                                return 1;
                            })
                        )
                    )
            )
        );
    }

    private static void restoreLuckyBlock(MinecraftServer server) {

        if (luckyPos == null) return;

        ServerLevel level = server.getLevel(luckyDimension);

        if (level == null || !level.isLoaded(luckyPos)) return;

        Block block = resolveBlock();

        if (!level.getBlockState(luckyPos).is(block)) {
            level.setBlockAndUpdate(
                luckyPos,
                block.defaultBlockState()
            );
        }
    }

    private static void trigger(
        ServerLevel level,
        ServerPlayer player,
        int requestedIndex
    ) {

        if (events.isEmpty()) {
            LOG.warn("Nenhum evento Lucky One Block foi carregado; gatilho ignorado.");
            return;
        }

        int index = requestedIndex >= 0 && requestedIndex < events.size()
            ? requestedIndex
            : ThreadLocalRandom.current().nextInt(events.size());

        LuckyEvent event = events.get(index);

        BlockPos position = luckyPos != null
            ? luckyPos
            : player.blockPosition();

        MinecraftServer server = level.getServer();

        for (String command : event.commands()) {

            try {

                CommandSourceStack source = server.createCommandSourceStack()
                    .withLevel(level)
                    .withPosition(Vec3.atCenterOf(position))
                    .withEntity(player)
                    .withSuppressedOutput();

                server.getCommands().performPrefixedCommand(source, command);

            } catch (Exception exception) {

                LOG.warn(
                    "Evento '{}' falhou no comando '{}': {}",
                    event.name(),
                    command,
                    exception.toString()
                );
            }
        }
    }

    private static Block resolveBlock() {

        Identifier id = Identifier.tryParse(blockId);

        if (id == null) return Blocks.GOLD_BLOCK;

        Block block = BuiltInRegistries.BLOCK.getValue(id);

        return block == null ? Blocks.GOLD_BLOCK : block;
    }

    private static void loadConfig() {

        try {

            if (!Files.exists(CFG)) return;

            JsonObject config = JsonParser
                .parseString(Files.readString(CFG))
                .getAsJsonObject();

            if (config.has("x") && config.has("y") && config.has("z")) {

                luckyPos = new BlockPos(
                    config.get("x").getAsInt(),
                    config.get("y").getAsInt(),
                    config.get("z").getAsInt()
                );
            }

            if (config.has("dimension")) {

                Identifier dimensionId = Identifier.tryParse(
                    config.get("dimension").getAsString()
                );

                if (dimensionId != null) {

                    luckyDimension = ResourceKey.create(
                        Registries.DIMENSION,
                        dimensionId
                    );
                }
            }

            if (config.has("block")) {
                blockId = config.get("block").getAsString();
            }

        } catch (Exception exception) {

            LOG.error("Erro lendo config do Lucky One Block.", exception);
        }
    }

    private static void saveConfig() {

        try {

            Files.createDirectories(CFG.getParent());

            JsonObject config = new JsonObject();

            if (luckyPos != null) {

                config.addProperty("x", luckyPos.getX());
                config.addProperty("y", luckyPos.getY());
                config.addProperty("z", luckyPos.getZ());

                config.addProperty(
                    "dimension",
                    luckyDimension.identifier().toString()
                );
            }

            config.addProperty("block", blockId);

            Files.writeString(CFG, config.toString());

        } catch (Exception exception) {

            LOG.error("Erro salvando config do Lucky One Block.", exception);
        }
    }
}
