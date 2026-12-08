package com.Bluerob369.mobsscale.client;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

public final class MobsScaleDebug {

    private static final String LINE = "[MobsScale] Running version " +
            FabricLoader.getInstance()
                    .getModContainer("mobsscale")
                    .map(c -> c.getMetadata().getVersion().getFriendlyString())
                    .orElse("unknown");

    public static void register() {
        DebugScreenEntries.register(
                Identifier.fromNamespaceAndPath("mobsscale", "version"),
                new DebugScreenEntry() {
                    @Override
                    public void display(DebugScreenDisplayer displayer, @Nullable Level level,
                                        @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
                        displayer.addLine(LINE);
                    }
                }
        );
    }

    private MobsScaleDebug() {}
}