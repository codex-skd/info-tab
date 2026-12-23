package com.skd.infotab;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = InfoTab.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AfkNameTagHandler {

    private static final String AFK_PREFIX_KEY = "info_tab.afk.prefix";

    private static final String AFK_PREFIX_FALLBACK = "[AFK] ";

    @SubscribeEvent
    public static void onRenderNameTag(RenderNameTagEvent event) {
        if (!Config.SHOW_AFK.get()) return;
        // Forge hands the event a render state, so the rendered entity has to be resolved
        // from the level before its tab list name can be inspected.
        if (!(event.getState() instanceof AvatarRenderState state)) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;

        if (!(mc.level.getEntity(state.id) instanceof Player player)) return;

        var connection = mc.getConnection();
        if (connection == null) return;

        PlayerInfo info = connection.getPlayerInfo(player.getUUID());
        if (info == null) return;

        Component tabName = info.getTabListDisplayName();
        if (tabName == null || !hasAfkPrefix(tabName)) return;

        Component content = event.getContent();
        if (content == null) content = player.getDisplayName();
        if (content == null || hasAfkPrefix(content)) return;

        Style creme = Style.EMPTY.withColor(
                TextColor.parseColor("#FFFDD0").result().orElse(
                        TextColor.fromLegacyFormat(ChatFormatting.WHITE)));

        MutableComponent newContent = Component.translatableWithFallback(AFK_PREFIX_KEY, AFK_PREFIX_FALLBACK).withStyle(creme)
                .append(content);
        event.setContent(newContent);
    }


    private static boolean hasAfkPrefix(Component component) {

        if (component.getContents() instanceof TranslatableContents translatable) {

            if (AFK_PREFIX_KEY.equals(translatable.getKey())) return true;

            for (Object arg : translatable.getArgs()) {

                if (arg instanceof Component argComponent && hasAfkPrefix(argComponent)) return true;

            }

        }

        for (Component sibling : component.getSiblings()) {

            if (hasAfkPrefix(sibling)) return true;

        }

        return component.getString().startsWith(AFK_PREFIX_FALLBACK);

    }
}
