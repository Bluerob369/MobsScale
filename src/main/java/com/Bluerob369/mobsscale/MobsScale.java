package com.Bluerob369.mobsscale;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MobsScale implements ModInitializer {
    public static final String MOD_ID = "mobsscale";
    public static final Logger LOGGER = LoggerFactory.getLogger("MobsScale");

    @Override
    public void onInitialize() {
        LOGGER.info("MobsScale initialized");
    }
}   