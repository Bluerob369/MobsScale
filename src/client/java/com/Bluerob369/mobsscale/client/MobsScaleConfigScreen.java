package com.Bluerob369.mobsscale.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MobsScaleConfigScreen extends Screen {
    private static final int[] DISTANCES = {8, 16, 24, 32, 48, 64};

    private final Screen parent;

    public MobsScaleConfigScreen(Screen parent) {
        super(Component.literal("MobsScale Settings"));
        this.parent = parent;
    }

    private static Component onOff(String name, boolean value) {
        return Component.literal(name + ": " + (value ? "ON" : "OFF"));
    }

    private static Component distanceLabel() {
        return Component.literal("Full detail distance: " + MobsScaleConfig.fullDetailDistance + " blocks");
    }

    @Override
    protected void init() {
        int w = 220;
        int x = this.width / 2 - w / 2;
        int y = this.height / 6;

        addRenderableWidget(new StringWidget(x, y - 20, w, 9, this.title, this.font));

        addRenderableWidget(Button.builder(onOff("MobsScale", MobsScaleConfig.enabled), b -> {
            MobsScaleConfig.enabled = !MobsScaleConfig.enabled;
            b.setMessage(onOff("MobsScale", MobsScaleConfig.enabled));
        }).bounds(x, y, w, 20).build());

        addRenderableWidget(Button.builder(distanceLabel(), b -> {
            int next = DISTANCES[0];
            for (int i = 0; i < DISTANCES.length; i++) {
                if (DISTANCES[i] == MobsScaleConfig.fullDetailDistance) {
                    next = DISTANCES[(i + 1) % DISTANCES.length];
                    break;
                }
            }
            MobsScaleConfig.fullDetailDistance = next;
            b.setMessage(distanceLabel());
        }).bounds(x, y + 26, w, 20).build());

        addRenderableWidget(Button.builder(onOff("Never skip Ender Dragon", MobsScaleConfig.exemptEnderDragon), b -> {
            MobsScaleConfig.exemptEnderDragon = !MobsScaleConfig.exemptEnderDragon;
            b.setMessage(onOff("Never skip Ender Dragon", MobsScaleConfig.exemptEnderDragon));
        }).bounds(x, y + 52, w, 20).build());

        addRenderableWidget(Button.builder(onOff("Never skip a single Wither", MobsScaleConfig.exemptSingleWither), b -> {
            MobsScaleConfig.exemptSingleWither = !MobsScaleConfig.exemptSingleWither;
            b.setMessage(onOff("Never skip a single Wither", MobsScaleConfig.exemptSingleWither));
        }).bounds(x, y + 78, w, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(x, y + 120, w, 20).build());
    }

    @Override
    public void onClose() {
        MobsScaleConfig.save();
        this.minecraft.setScreenAndShow(parent);
    }
}
