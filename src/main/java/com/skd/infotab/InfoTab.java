package com.skd.infotab;

import com.mojang.logging.LogUtils;
import com.skd.infotab.network.ActivityPingPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkProtocol;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraftforge.network.SimpleChannel;
import org.slf4j.Logger;

@Mod(InfoTab.MODID)
public class InfoTab {

    public static final String MODID = "info_tab";

    public static final Logger LOGGER = LogUtils.getLogger();

    private static final PlayerListHandler HANDLER = new PlayerListHandlerForge();

    public static final SimpleChannel CHANNEL = ChannelBuilder
            .named(InfoTab.MODID + ":main")
            .networkProtocolVersion(1)
            .simpleChannel();

    public InfoTab(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        registerPackets();
    }

    private static void registerPackets() {
        CHANNEL.messageBuilder(ActivityPingPacket.class, NetworkProtocol.PLAY)
                .codec(ActivityPingPacket.STREAM_CODEC)
                .direction(PacketFlow.SERVERBOUND)
                .consumerMainThread((payload, ctx) -> {
                    ServerPlayer player = ctx.getSender();
                    if (player != null) {
                        AfkTracker.updateActivity(player);
                    }
                })
                .add();
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ModEventHandler {

        @SubscribeEvent
        public static void registerCommands(RegisterCommandsEvent event) {
            LOGGER.debug("Registering /infotab commands");
            CustomCommands.registerCommands(event.getDispatcher());
        }

        @SubscribeEvent
        public static void onPlayerConnect(PlayerEvent.PlayerLoggedInEvent event) {
            PlayerListHandler.playerList.add(event.getEntity());
            refreshPlayer(event);
        }

        @SubscribeEvent
        public static void onPlayerDisconnect(PlayerEvent.PlayerLoggedOutEvent event) {
            PlayerListHandler.playerList.remove(event.getEntity());
        }

        @SubscribeEvent
        public static void onPlayerDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
            refreshPlayer(event);
        }

        @SubscribeEvent
        public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
            refreshPlayer(event);
        }

        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void changeTabListName(PlayerEvent.TabListNameFormat event) {
            var player = event.getEntity();
            Component currentName = event.getDisplayName();
            if (currentName == null) {
                currentName = player.getName();
            }

            boolean afk = false;
            if (Config.SHOW_AFK.get() && player instanceof ServerPlayer sp) {
                afk = AfkTracker.isAfk(sp);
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

            event.setDisplayName(newName);
        }

        private static void refreshPlayer(PlayerEvent event) {
            event.getEntity().refreshDisplayName();
            if (event.getEntity() instanceof ServerPlayer sp) {
                sp.refreshTabListName();
            }
        }
    }
}
