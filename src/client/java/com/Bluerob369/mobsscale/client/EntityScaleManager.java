package com.Bluerob369.mobsscale.client;

public class EntityScaleManager {
    public static final EntityScaleManager INSTANCE = new EntityScaleManager();

    private ScaleLevel level = ScaleLevel.FULL;
    private int tickCounter = 0;

    public void update() {
        level = ScaleLevel.fromFps(FpsMonitor.INSTANCE.getFps());
    }

    public boolean shouldAnimate() {
        if (level == ScaleLevel.OFF) return false;
        tickCounter++;
        return (tickCounter % level.getSkipFactor()) == 0;
    }

    public ScaleLevel getLevel() {
        return level;
    }
}   