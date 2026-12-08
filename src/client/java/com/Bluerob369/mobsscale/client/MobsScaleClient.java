package com.Bluerob369.mobsscale.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class MobsScaleClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MobsScaleConfig.load();
        MobsScaleDebug.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            FpsMonitor.INSTANCE.tick();
            EntityScaleManager.INSTANCE.update();
        });
    }
}