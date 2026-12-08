package com.example.pinghud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;

/**
 * Draws the current ping in the top right corner of the HUD.
 */
public final class PingHudOverlay {
    private static final int PADDING = 4;
    private static final int MARGIN = 4;
    private static final int BACKGROUND = 0x90000000;
    private static final long SAMPLE_INTERVAL_MS = 500;

    private static int cachedPing = -1;
    private static long lastSampleTime;

    private PingHudOverlay() {
    }

    public static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.getConnection() == null) {
            return;
        }
        if (minecraft.options.hideGui) {
            return;
        }

        long now = System.currentTimeMillis();
        if (now - lastSampleTime >= SAMPLE_INTERVAL_MS || cachedPing < 0) {
            cachedPing = readPing(minecraft.getConnection());
            lastSampleTime = now;
        }
        if (cachedPing < 0) {
            return;
        }

        Font font = minecraft.font;
        Component text = Component.literal(cachedPing + " ms");
        int textWidth = font.width(text);
        int width = textWidth + PADDING * 2;
        int height = font.lineHeight + PADDING * 2 - 1;
        int x = graphics.guiWidth() - width - MARGIN;
        int y = MARGIN;

        graphics.fill(x, y, x + width, y + height, BACKGROUND);
        graphics.drawString(font, text, x + PADDING, y + PADDING, 0xFFFFFF, true);
    }

    private static int readPing(ClientPacketListener connection) {
        if (Minecraft.getInstance().player == null) {
            return -1;
        }
        PlayerInfo info = connection.getPlayerInfo(Minecraft.getInstance().player.getUUID());
        if (info == null) {
            return -1;
        }
        return info.getLatency();
    }
}
