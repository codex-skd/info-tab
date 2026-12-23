package com.skd.infotab;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;

public class InfoTabClient implements ClientModInitializer {

    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitializeClient() {
        // AFK name tags and the activity ping sender only ever run on a client: the dedicated
        // server never loads this entrypoint, so no client-only class is touched there.
        ClientTickEvents.END_CLIENT_TICK.register(AfkActivityClientHandler::onClientTick);
    }
}
