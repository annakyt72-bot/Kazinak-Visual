package ru.kazinakvisual;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public final class ModuleConfig {
    private static final Properties P = new Properties();
    private static final Path FILE = Path.of("config", "kazinakvisual.properties");
    private static final int[] COLORS = {0xFF9B59D0, 0xFF42A5F5, 0xFF26A69A, 0xFFFFB74D, 0xFFEF5350, 0xFFE0E0E0};
    private ModuleConfig() {}

    public static void load() {
        try {
            Files.createDirectories(FILE.getParent());
            if (Files.exists(FILE)) try (InputStream in = Files.newInputStream(FILE)) { P.load(in); }
        } catch (IOException ignored) {}
    }
    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) { P.store(out, "KazinakVisual settings"); }
        } catch (IOException ignored) {}
    }
    private static String k(String module, String setting) { return module + "." + setting; }

    public static boolean enabled(String module) { return Boolean.parseBoolean(P.getProperty(k(module, "enabled"), "false")); }
    public static void toggle(String module) { P.setProperty(k(module, "enabled"), Boolean.toString(!enabled(module))); save(); }
    public static int opacity(String module) { return number(k(module, "opacity"), 75); }
    public static void opacityNext(String module) { int v = opacity(module); P.setProperty(k(module, "opacity"), Integer.toString(v >= 100 ? 25 : Math.min(100, v + 15))); save(); }
    public static int scale(String module) { return number(k(module, "scale"), 100); }
    public static void scaleNext(String module) { int v = scale(module); P.setProperty(k(module, "scale"), Integer.toString(v >= 200 ? 50 : Math.min(200, v + 25))); save(); }
    public static String mode(String module) { return P.getProperty(k(module, "mode"), "Default"); }
    public static void modeNext(String module) {
        String v = mode(module);
        P.setProperty(k(module, "mode"), v.equals("Default") ? "Compact" : v.equals("Compact") ? "Detailed" : "Default");
        save();
    }
    private static int number(String key, int fallback) {
        try { return Integer.parseInt(P.getProperty(key, Integer.toString(fallback))); }
        catch (NumberFormatException ignored) { return fallback; }
    }
    public static int themeColor() {
        int index = Math.max(0, Math.min(COLORS.length - 1, number("interface.color", 0)));
        return COLORS[index];
    }
    public static String themeName() {
        return switch (Math.max(0, Math.min(COLORS.length - 1, number("interface.color", 0)))) {
            case 1 -> "Blue"; case 2 -> "Turquoise"; case 3 -> "Orange"; case 4 -> "Red"; case 5 -> "White"; default -> "Purple";
        };
    }
    public static void nextThemeColor() {
        int next = (number("interface.color", 0) + 1) % COLORS.length;
        P.setProperty("interface.color", Integer.toString(next));
        save();
    }
}
