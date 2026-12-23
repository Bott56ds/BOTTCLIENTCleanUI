package com.bottmc.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BottMenuScreen extends Screen {
    public BottMenuScreen() {
        super(Text.literal("Bott Client"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2 - 60;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Theme: " + BottFeatures.currentTheme.label),
            btn -> {
                BottFeatures.cycleTheme();
                btn.setMessage(Text.literal("Theme: " + BottFeatures.currentTheme.label));
            }
        ).dimensions(cx - 105, cy, 210, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("FPS Optimizer: " + (BottFeatures.fpsOptimizer ? "ON" : "OFF")),
            btn -> {
                BottFeatures.fpsOptimizer = !BottFeatures.fpsOptimizer;
                if (BottFeatures.fpsOptimizer && this.client != null) {
                    BottFeatures.applyFpsOptimizer(this.client);
                }
                btn.setMessage(Text.literal("FPS Optimizer: " + (BottFeatures.fpsOptimizer ? "ON" : "OFF")));
            }
        ).dimensions(cx - 105, cy + 26, 210, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Item Size (Non-Block): " + String.format("%.2fx", BottFeatures.itemScale)),
            btn -> {
                BottFeatures.itemScale += 0.15f;
                if (BottFeatures.itemScale > 1.75f) BottFeatures.itemScale = 0.40f;
                btn.setMessage(Text.literal("Item Size (Non-Block): " + String.format("%.2fx", BottFeatures.itemScale)));
            }
        ).dimensions(cx - 105, cy + 52, 210, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Auction Icon Search"),
            btn -> {
                if (this.client != null) {
                    this.client.setScreen(new AuctionIconPicker());
                }
            }
        ).dimensions(cx - 105, cy + 78, 210, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int panelW = 240;
        int panelH = 140;
        int px = (this.width - panelW) / 2;
        int py = (this.height - panelH) / 2 - 12;

        if (BottFeatures.currentTheme == BgTheme.CLEAR) {
            ctx.fill(px, py, px + panelW, py + panelH, 0x66161820);
        } else {
            ctx.fill(0, 0, this.width, this.height, BottFeatures.currentTheme.resolveBackdropArgb());
            ctx.fill(px, py, px + panelW, py + panelH, BottFeatures.currentTheme.cardArgb);
        }

        ctx.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, py + 8, 0xFFFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }
}
