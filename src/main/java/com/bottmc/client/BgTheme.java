package com.bottmc.client;

import java.awt.Color;

public enum BgTheme {
    CLEAR("Clear / Transparent", 0x00000000, 0x991E1F29),
    DARK("Dark Theme",           0xDD12131A, 0xEE1C1E26),
    MIDNIGHT("Midnight Blue",    0xDD0B132B, 0xEE1C2541),
    CHROMA("RGB Chroma",         0xCC12121A, 0xEE1B1B24);

    public final String label;
    public final int backdropArgb;
    public final int cardArgb;

    BgTheme(String label, int backdropArgb, int cardArgb) {
        this.label = label;
        this.backdropArgb = backdropArgb;
        this.cardArgb = cardArgb;
    }

    public int resolveBackdropArgb() {
        if (this == CHROMA) {
            float hue = (System.currentTimeMillis() % 6000L) / 6000.0f;
            int rgb = Color.HSBtoRGB(hue, 0.45f, 0.14f) & 0x00FFFFFF;
            return 0xBB000000 | rgb;
        }
        return backdropArgb;
    }
}
