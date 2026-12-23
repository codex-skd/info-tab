package com.skd.infotab;

import com.mojang.logging.LogUtils;
import com.skd.infotab.network.ActivityPingPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;

public class InfoTab implements ModInitializer {

    public static final String MODID = "info_tab";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final PlayerListHandler HANDLER = new PlayerListHandlerFabric();

    @Override
    public void onInitialize() {
        Config.load();
        registerPackets();
        registerEvents();
    }

    private void registerPackets() {
        PayloadTypeRegistry.serverboundPlay().register(ActivityPingPacket.TYPE, ActivityPingPacket.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ActivityPingPacket.TYPE, (payload, context) ->
                AfkTracker.updateActivity(context.player()));
    }

    private void registerEvents() {
        CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, selection) ->
                CustomCommands.registerCommands(dispatcher));

        ServerPlayerEvents.JOIN.register(player -> PlayerListHandler.playerList.add(player));
        ServerPlayerEvents.LEAVE.register(player -> {
            PlayerListHandler.playerList.remove(player);
            AfkTracker.removePlayer(player);
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> refreshPlayer(newPlayer));
        ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register(
                (player, origin, destination) -> refreshPlayer(player));

        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> trackActivity(player));
        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> trackActivity(player));
        UseItemCallback.EVENT.register((player, level, hand) -> trackActivity(player));
        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> trackActivity(player));
        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, bound) -> AfkTracker.updateActivity(sender));

        AfkTracker.registerEvents();
    }

    private InteractionResult trackActivity(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            AfkTracker.updateActivity(serverPlayer);
        }
        return InteractionResult.PASS;
    }

    /**
     * Re-sends a player's tab list name so every client renders the new dimension/AFK tag.
     */
    public static void refreshPlayer(ServerPlayer player) {
        MinecraftServer server = player.level().getServer();
        if (server != null) {
            server.getPlayerList().broadcastAll(
                    new ClientboundPlayerInfoUpdatePacket(ClientboundPlayerInfoUpdatePacket.Action.UPDATE_DISPLAY_NAME, player));
        }
    }

    /**
     * Builds the tab list name: optional [AFK] prefix plus the dimension tag before or after the name.
     */
    public static MutableComponent makeTabListName(Player player) {
        Component currentName = player.getDisplayName();

        boolean afk = false;
        if (Config.SHOW_AFK.get() && player instanceof ServerPlayer serverPlayer) {
            afk = AfkTracker.isAfk(serverPlayer);
        }

        MutableComponent newName = Component.literal("");

        if (afk) {
            MutableComponent afkTag = Component.translatableWithFallback("info_tab.afk.prefix", "[AFK] ");
            Style creme = Style.EMPTY.withColor(
                    TextColor.parseColor("#FFFDD0").result().orElse(
                            TextColor.fromLegacyFormat(ChatFormatting.WHITE)));
            newName.append(afkTag.withStyle(creme));
        }

        if (Config.SHOW_DIMENSION.get()) {
            String color = Config.DEFAULT_COLOR.get();
            MutableComponent dimComponent = HANDLER.makeDimensionComponent(player, color);
            if (Config.DIM_POSITION.get() == CommonUtils.DimensionPosition.PREPEND) {
                newName.append(dimComponent).append(" ").append(currentName);
            } else {
                newName.append(currentName).append(" ").append(dimComponent);
            }
        } else {
            newName.append(currentName);
        }

        return newName;
    }
}
