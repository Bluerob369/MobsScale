package com.Bluerob369.mobsscale.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class MobsScaleConfig {
    public static boolean enabled = true;
    public static int fullDetailDistance = 16;
    public static boolean exemptEnderDragon = true;
    public static boolean exemptSingleWither = true;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("mobsscale.json");

    private static class Data {
        boolean enabled = true;
        int fullDetailDistance = 16;
        boolean exemptEnderDragon = true;
        boolean exemptSingleWither = true;
    }

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try (Reader reader = Files.newBufferedReader(FILE)) {
            Data d = GSON.fromJson(reader, Data.class);
            if (d == null) return;
            enabled = d.enabled;
            fullDetailDistance = Math.max(4, Math.min(128, d.fullDetailDistance));
            exemptEnderDragon = d.exemptEnderDragon;
            exemptSingleWither = d.exemptSingleWither;
        } catch (Exception e) {
            System.err.println("[MobsScale] Could not read config, using defaults: " + e);
        }
    }

    public static void save() {
        Data d = new Data();
        d.enabled = enabled;
        d.fullDetailDistance = fullDetailDistance;
        d.exemptEnderDragon = exemptEnderDragon;
        d.exemptSingleWither = exemptSingleWither;
        try (Writer writer = Files.newBufferedWriter(FILE)) {
            GSON.toJson(d, writer);
        } catch (Exception e) {
            System.err.println("[MobsScale] Could not save config: " + e);
        }
    }

    private MobsScaleConfig() {}
}
