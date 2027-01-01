package ru.kazinakvisual;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public final class KazinakVisualHud {
    private static double lastX, lastZ;
    private static long lastSample;
    private static double speed;
    private KazinakVisualHud() {}

    public static void register() {
        HudElementRegistry.addLast(Identifier.of("kazinakvisual", "info_hud"), KazinakVisualHud::render);
    }

    private static void render(DrawContext context, net.minecraft.client.render.RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.options.hudHidden) return;

        List<String> lines = new ArrayList<>();
        if (ModuleConfig.enabled("Coordinates")) {
            lines.add(String.format("XYZ: %.1f / %.1f / %.1f", client.player.getX(), client.player.getY(), client.player.getZ()));
        }
        if (ModuleConfig.enabled("FPSDisplay")) {
            lines.add("FPS: " + client.getCurrentFps());
        }
        if (ModuleConfig.enabled("PingDisplay")) {
            var handler = client.getNetworkHandler();
            var entry = handler == null ? null : handler.getPlayerListEntry(client.player.getUuid());
            lines.add("Ping: " + (entry == null ? "--" : entry.getLatency()) + " ms");
        }
        if (ModuleConfig.enabled("ServerInfo")) {
            var server = client.getCurrentServerEntry();
            lines.add("Server: " + (server == null ? "Singleplayer" : server.address));
        }
        if (ModuleConfig.enabled("Speedometer")) {
            long now = System.currentTimeMillis();
            if (lastSample == 0L) {
                lastX = client.player.getX();
                lastZ = client.player.getZ();
                lastSample = now;
            } else if (now - lastSample >= 250L) {
                double dx = client.player.getX() - lastX;
                double dz = client.player.getZ() - lastZ;
                speed = Math.sqrt(dx * dx + dz * dz) * 4.0;
                lastX = client.player.getX();
                lastZ = client.player.getZ();
                lastSample = now;
            }
            lines.add(String.format("Speed: %.2f blocks/s", speed));
        }

        int y = 8;
        int accent = ModuleConfig.themeColor();
        for (String line : lines) {
            int opacity = ModuleConfig.opacity("HUD");
            int bg = (Math.max(0, Math.min(100, opacity)) * 255 / 100) << 24;
            int width = client.textRenderer.getWidth(line);
            context.fill(5, y - 3, 13 + width, y + 10, bg);
            context.fill(5, y - 3, 7, y + 10, accent);
            context.drawText(client.textRenderer, line, 11, y, 0xFFFFFFFF, true);
            y += 14;
        }
    }
}
