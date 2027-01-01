package ru.kazinakvisual;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import java.util.List;

public final class KazinakVisualScreen extends Screen {
    private static final int PANEL = 0xF014141A;
    private static final int PANEL_ALT = 0xFF1D1D25;
    private static final int ACCENT = 0xFF9B59D0;
    private static final List<String> CATEGORIES = List.of("Combat", "Visuals", "Movement", "Player", "CrystalCraft", "Interface");
    private static final List<String> MODULES = List.of("HitSound", "TargetHUD", "CPS", "ArmorHUD", "TotemCounter", "FullBright", "ChinaHat", "Trails", "Sprint", "Freelook", "Zoom", "Coordinates", "PingDisplay", "FPSDisplay", "AutoZaxod");
    private String category = "Visuals";
    private String selected = "FullBright";
    private int panelX, panelY, panelW = 520, panelH = 310;

    public KazinakVisualScreen() { super(Text.literal("KazinakVisual")); }

    @Override
    protected void init() {
        clearChildren();
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        int y = panelY + 58;
        for (String item : CATEGORIES) {
            addDrawableChild(ButtonWidget.builder(Text.literal(item), b -> { category = item; selected = item.equals("CrystalCraft") ? "AutoZaxod" : item.equals("Visuals") ? "FullBright" : item; clearAndInit(); })
                    .dimensions(panelX + 12, y, 112, 22).build());
            y += 27;
        }
        int moduleY = panelY + 58;
        for (String module : modulesForCategory()) {
            final String name = module;
            addDrawableChild(ButtonWidget.builder(Text.literal((name.equals(selected) ? "◆ " : "") + name + "   [OFF]"), b -> { selected = name; clearAndInit(); })
                    .dimensions(panelX + 140, moduleY, 170, 22).build());
            moduleY += 27;
            if (moduleY > panelY + panelH - 38) break;
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(panelX + panelW - 88, panelY + panelH - 30, 76, 20).build());
    }

    private List<String> modulesForCategory() {
        return switch (category) {
            case "Combat" -> List.of("HitSound", "TargetHUD", "CPS", "ArmorHUD", "TotemCounter", "PotionHUD", "Crosshair", "HitParticles");
            case "Visuals" -> List.of("FullBright", "ChinaHat", "Wings", "Trails", "CustomFog", "NameTags", "ItemPhysics", "DamageParticles");
            case "Movement" -> List.of("Sprint", "AutoJump", "Freelook", "Zoom", "ToggleSneak");
            case "Player" -> List.of("AutoTotem", "AutoArmor", "InventoryHUD", "Coordinates", "Speedometer", "PingDisplay", "FPSDisplay");
            case "CrystalCraft" -> List.of("AutoZaxod", "ServerInfo", "AutoMessage", "ServerSwitcher");
            default -> List.of("Theme", "HUD Editor", "Search", "Keybinds", "Reset Settings");
        };
    }

    // Do not invoke Minecraft's blurred screen background: it can be requested
    // twice in the same frame by the screen render pipeline on 1.21.11.
    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // Background is drawn once in render() without the blur pipeline.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x99000000);
        panelX = (width - panelW) / 2; panelY = (height - panelH) / 2;
        context.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        context.fill(panelX, panelY, panelX + panelW, panelY + 38, PANEL_ALT);
        context.fill(panelX, panelY, panelX + 4, panelY + panelH, ACCENT);
        context.drawText(textRenderer, "KazinakVisual", panelX + 16, panelY + 14, 0xFFFFFFFF, true);
        context.drawText(textRenderer, "1.0.0  |  Fabric 1.21.11", panelX + panelW - 160, panelY + 15, 0xFFB7AFC0, false);
        context.drawText(textRenderer, "CATEGORIES", panelX + 16, panelY + 45, 0xFFB7AFC0, false);
        context.drawText(textRenderer, "MODULES", panelX + 144, panelY + 45, 0xFFB7AFC0, false);
        context.drawText(textRenderer, "SETTINGS", panelX + 330, panelY + 45, 0xFFB7AFC0, false);
        context.fill(panelX + 322, panelY + 54, panelX + panelW - 12, panelY + panelH - 40, PANEL_ALT);
        context.drawText(textRenderer, selected, panelX + 334, panelY + 68, 0xFFFFFFFF, true);
        context.drawText(textRenderer, "Module configuration", panelX + 334, panelY + 88, 0xFFB7AFC0, false);
        if (selected.equals("AutoZaxod")) {
            context.drawText(textRenderer, "Reconnect: OFF", panelX + 334, panelY + 122, 0xFFE0D5E8, false);
            context.drawText(textRenderer, "Server: not configured", panelX + 334, panelY + 142, 0xFFE0D5E8, false);
            context.drawText(textRenderer, "Mode: Grief", panelX + 334, panelY + 162, 0xFFE0D5E8, false);
            context.drawText(textRenderer, "Choose server details in next build", panelX + 334, panelY + 190, 0xFFB7AFC0, false);
        } else {
            context.drawText(textRenderer, "Select a module to view options.", panelX + 334, panelY + 122, 0xFFE0D5E8, false);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
