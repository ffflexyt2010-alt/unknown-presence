package com.mcbros.unknownpresence;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/**
 * UNKNOWN PRESENCE - first server-only prototype.
 * All sounds are vanilla sounds, so clients do not need this mod or a resource pack.
 */
public final class UnknownPresence implements ModInitializer {
    private static final Random RANDOM = new Random();
    private static final Map<UUID, Long> NEXT_EVENT_TICK = new HashMap<>();

    // 20 ticks = 1 second. Keep events uncommon so they remain surprising.
    private static final long MIN_COOLDOWN_TICKS = 20L * 150L;
    private static final long MAX_COOLDOWN_TICKS = 20L * 360L;

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(UnknownPresence::onServerTick);
    }

    private static void onServerTick(MinecraftServer server) {
        long now = server.getTickCount();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            UUID id = player.getUUID();
            long next = NEXT_EVENT_TICK.getOrDefault(id, now + 20L * 90L);
            if (now < next) continue;

            // One roll per eligible player every tick; event rate is intentionally low.
            if (RANDOM.nextDouble() > 0.00020D) continue;

            triggerEvent(player);
            long cooldown = MIN_COOLDOWN_TICKS
                    + (long) (RANDOM.nextDouble() * (MAX_COOLDOWN_TICKS - MIN_COOLDOWN_TICKS));
            NEXT_EVENT_TICK.put(id, now + cooldown);
        }
        NEXT_EVENT_TICK.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
    }

    private static void triggerEvent(ServerPlayer player) {
        int event = RANDOM.nextInt(4);
        switch (event) {
            case 0 -> {
                player.sendSystemMessage(Component.literal("§8[ UNKNOWN ] §7You feel like someone is watching you."));
                player.playSound(SoundEvents.AMBIENT_CAVE, 1.0F, 0.55F);
            }
            case 1 -> {
                player.sendSystemMessage(Component.literal("§8[ UNKNOWN ] §f..."));
                player.playSound(SoundEvents.ENDERMAN_STARE, 1.0F, 0.65F);
            }
            case 2 -> {
                player.sendSystemMessage(Component.literal("§4HEROBRINE joined the game"));
                player.playSound(SoundEvents.ENDERMAN_SCREAM, 1.0F, 0.8F);
            }
            default -> {
                player.sendSystemMessage(Component.literal("§8You hear breathing right behind you."));
                player.playSound(SoundEvents.WARDEN_HEARTBEAT, 1.0F, 0.7F);
            }
        }
    }
}
