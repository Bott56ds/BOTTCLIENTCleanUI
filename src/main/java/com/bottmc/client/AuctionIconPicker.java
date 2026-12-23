package com.bottmc.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AuctionIconPicker extends Screen {
    private final List<ItemStack> allItems = new ArrayList<>();
    private final List<ItemStack> filteredItems = new ArrayList<>();
    private TextFieldWidget searchBox;
    private String searchQuery = "";
    private int scrollOffset = 0;

    private final int cols = 9;
    private final int slotSize = 20;
    private final int maxRows = 6;

    public AuctionIconPicker() {
        super(Text.literal("Auction Icon Search"));
    }

    @Override
    protected void init() {
        allItems.clear();
        for (Item item : Registries.ITEM) {
            if (item == Items.AIR) continue;
            allItems.add(new ItemStack(item));
        }

        int gridW = cols * slotSize;
        int gridX = (this.width - gridW) / 2;
        int gridY = (this.height - (maxRows * slotSize)) / 2;

        searchBox = new TextFieldWidget(this.textRenderer, gridX, gridY - 24, gridW, 18, Text.literal("Search items..."));
        searchBox.setText(searchQuery);
        searchBox.setChangedListener(q -> {
            this.searchQuery = q;
            applyFilter();
        });
        this.addDrawableChild(searchBox);
        this.setInitialFocus(searchBox);

        applyFilter();
    }

    private void applyFilter() {
        filteredItems.clear();
        String q = searchQuery == null ? "" : searchQuery.trim().toLowerCase(Locale.ROOT);
        for (ItemStack stack : allItems) {
            String name = stack.getName().getString().toLowerCase(Locale.ROOT);
            if (q.isEmpty() || name.contains(q)) {
                filteredItems.add(stack);
            }
        }
        scrollOffset = 0;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int maxRowsTotal = (int) Math.ceil(filteredItems.size() / (double) cols);
        int maxScroll = Math.max(0, maxRowsTotal - maxRows);
        scrollOffset = Math.max(0, Math.min(maxScroll, scrollOffset - (int) Math.signum(verticalAmount)));
        return true;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        if (BottFeatures.currentTheme == BgTheme.CLEAR) {
            ctx.fill(0, 0, this.width, this.height, 0x44101218);
        } else {
            ctx.fill(0, 0, this.width, this.height, BottFeatures.currentTheme.resolveBackdropArgb());
        }

        int gridX = (this.width - (cols * slotSize)) / 2;
        int gridY = (this.height - (maxRows * slotSize)) / 2;
        int startIndex = scrollOffset * cols;

        for (int i = 0; i < cols * maxRows && startIndex + i < filteredItems.size(); i++) {
            ItemStack stack = filteredItems.get(startIndex + i);
            int sx = gridX + (i % cols) * slotSize;
            int sy = gridY + (i / cols) * slotSize;

            boolean hovered = mouseX >= sx && mouseX < sx + slotSize && mouseY >= sy && mouseY < sy + slotSize;
            ctx.fill(sx, sy, sx + slotSize - 2, sy + slotSize - 2, hovered ? 0x995B4BFF : 0x55181A24);
            ctx.drawItem(stack, sx + 1, sy + 1);
            if (hovered) {
                ctx.drawItemTooltip(this.textRenderer, stack, mouseX, mouseY);
            }
        }
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int gridX = (this.width - (cols * slotSize)) / 2;
            int gridY = (this.height - (maxRows * slotSize)) / 2;
            int startIndex = scrollOffset * cols;

            for (int i = 0; i < cols * maxRows && startIndex + i < filteredItems.size(); i++) {
                int sx = gridX + (i % cols) * slotSize;
                int sy = gridY + (i / cols) * slotSize;
                if (mouseX >= sx && mouseX < sx + slotSize && mouseY >= sy && mouseY < sy + slotSize) {
                    ItemStack clicked = filteredItems.get(startIndex + i);
                    String itemName = clicked.getName().getString();
                    if (this.client != null && this.client.player != null) {
                        this.client.player.networkHandler.sendChatCommand("ah " + itemName);
                        this.close();
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
