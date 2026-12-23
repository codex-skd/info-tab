package com.skd.infotab.network;

import com.skd.infotab.AfkTracker;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ActivityPingPacket {

    public ActivityPingPacket() {
    }

    public ActivityPingPacket(FriendlyByteBuf buf) {
    }

    public static void encode(ActivityPingPacket msg, FriendlyByteBuf buf) {
    }

    public static ActivityPingPacket decode(FriendlyByteBuf buf) {
        return new ActivityPingPacket(buf);
    }

    public static void handle(ActivityPingPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        ServerPlayer player = context.getSender();
        if (player != null) {
            AfkTracker.updateActivity(player);
        }
        context.setPacketHandled(true);
    }
}
