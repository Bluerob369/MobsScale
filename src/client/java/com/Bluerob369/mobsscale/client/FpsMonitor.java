package com.Bluerob369.mobsscale.client;

import java.util.ArrayDeque;

public class FpsMonitor {
    public static final FpsMonitor INSTANCE = new FpsMonitor();

    private static final int WINDOW_SIZE = 60; // 1 second at 60fps
    private final ArrayDeque<Long> frameTimes = new ArrayDeque<>();
    private long lastFrameTime = System.nanoTime();
    private int currentFps = 60;

    public void tick() {
        long now = System.nanoTime();
        long delta = now - lastFrameTime;
        lastFrameTime = now;

        frameTimes.addLast(delta);
        if (frameTimes.size() > WINDOW_SIZE) {
            frameTimes.removeFirst();
        }

        if (frameTimes.size() >= 10) {
            long total = 0;
            for (long t : frameTimes) total += t;
            long avgNanos = total / frameTimes.size();
            currentFps = (int) (1_000_000_000L / avgNanos);
        }
    }

    public int getFps() {
        return currentFps;
    }
}   