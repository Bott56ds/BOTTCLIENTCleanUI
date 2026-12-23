package com.bottmc.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.particle.ParticlesMode;

public class BottFeatures {
    // Theme state
    public static BgTheme currentTheme = BgTheme.CLEAR;
    public static int customBgArgb = 0xAA181822;

    // FPS Optimizer
    public static boolean fpsOptimizer = true;
    public static boolean optDisableParticles = true;
    public static boolean optFastClouds = true;
    public static boolean optDisableEntityShadows = true;

    // Item Size Changer (non-block items only)
    public static boolean itemSizeEnabled = true;
    public static float itemScale = 0.85f;

    public static void applyFpsOptimizer(MinecraftClient mc) {
        if (!fpsOptimizer || mc == null || mc.options == null) return;
        var opts = mc.options;
        if (optDisableEntityShadows) {
            opts.getEntityShadows().setValue(false);
        }
        if (optFastClouds) {
            opts.getCloudRenderMode().setValue(CloudRenderMode.FAST);
        }
        if (optDisableParticles) {
            opts.getParticles().setValue(ParticlesMode.MINIMAL);
        }
        opts.getBiomeBlendRadius().setValue(0);
        opts.getVignette().setValue(false);
    }

    public static void cycleTheme() {
        BgTheme[] values = BgTheme.values();
        currentTheme = values[(currentTheme.ordinal() + 1) % values.length];
    }
}
