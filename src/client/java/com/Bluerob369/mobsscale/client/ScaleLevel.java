package com.Bluerob369.mobsscale.client;

public enum ScaleLevel {
    FULL(1),       // every tick
    REDUCED(2),    // every 2nd tick
    MINIMAL(3),    // every 3rd tick
    OFF(4);        // never animate

    private final int skipFactor;

    ScaleLevel(int skipFactor) {
        this.skipFactor = skipFactor;
    }

    public int getSkipFactor() {
        return skipFactor;
    }

    public static ScaleLevel fromFps(int fps) {
        if (fps >= 55) return FULL;
        if (fps >= 35) return REDUCED;
        if (fps >= 20) return MINIMAL;
        return OFF;
    }
}   