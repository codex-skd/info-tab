package com.skd.infotab.network;

import com.skd.infotab.InfoTab;
import net.minecraft.resources.ResourceLocation;

/**
 * Client -&gt; server channel used to report input activity. 1.20.1 networking is channel based
 * (no payload types), so this only exposes the channel id.
 */
public final class ActivityPingPacket {

    public static final ResourceLocation CHANNEL = new ResourceLocation(InfoTab.MODID, "activity_ping");

    private ActivityPingPacket() {
    }
}
