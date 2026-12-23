package com.skd.infotab;

import com.skd.infotab.network.ActivityPingPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

/**
 * Detects mouse/keyboard/look input on the client while playing (no GUI open)
 * and pings the server so AFK status resets even without a world interaction
 * or a position change (e.g. just looking around).
 */
public class AfkActivityClientHandler {

    private static final long PING_INTERVAL_MS = 3000;

    private static boolean inputDetected = false;
    private static float lastYaw = Float.NaN;
    private static float lastPitch = Float.NaN;
    private static long lastPingTime = 0;

    public static void onInput() {
        inputDetected = true;
    }

    public static void onClientTick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null || mc.screen != null) {
            lastYaw = Float.NaN;
            lastPitch = Float.NaN;
            return;
        }

        if (!Float.isNaN(lastYaw) && (player.getYRot() != lastYaw || player.getXRot() != lastPitch)) {
            inputDetected = true;
        }
        lastYaw = player.getYRot();
        lastPitch = player.getXRot();

        if (!inputDetected) return;

        long now = System.currentTimeMillis();
        if (now - lastPingTime < PING_INTERVAL_MS) return;

        lastPingTime = now;
        inputDetected = false;
        ClientPlayNetworking.send(new ActivityPingPacket());
    }
}
