package com.yaru.tooltipscaler.tooltip;

public class TooltipScrollManager {

    private static int offset = 0;

    private static boolean renderedThisFrame = false;


    public static int getOffset() {
        return offset;
    }


    public static void scroll(int amount) {
        offset += amount * 10;

    }


    public static void reset() {
        offset = 0;
    }


    public static void tooltipShown() {
        renderedThisFrame = true;
    }


    public static boolean isTooltipActive() {
        return renderedThisFrame;
    }


    public static void endFrame() {

        if (!renderedThisFrame) {
            offset = 0;
        }

        renderedThisFrame = false;
    }
}