package dev.veyl.hitbox;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class HitboxConfig {
    private static final Path FILE = Path.of("config", "veyl-hitbox.properties");
    private static boolean enabled = true;
    private static boolean playersOnly = true;
    private static float extraMargin = 1.0F;

    private HitboxConfig() {}

    public static void load() {
        try {
            Files.createDirectories(FILE.getParent());
            if (!Files.exists(FILE)) { save(); return; }
            for (String line : Files.readAllLines(FILE)) {
                String[] parts = line.split("=", 2);
                if (parts.length != 2) continue;
                String key = parts[0].trim();
                String value = parts[1].trim();
                if (key.equals("enabled")) enabled = Boolean.parseBoolean(value);
                if (key.equals("players_only")) playersOnly = Boolean.parseBoolean(value);
                if (key.equals("extra_margin")) {
                    try { float configured = Float.parseFloat(value); extraMargin = configured == 0.15F ? 1.0F : Math.max(0.0F, Math.min(1.5F, configured)); }
                    catch (NumberFormatException ignored) { extraMargin = 1.0F; }
                }
            }
        } catch (IOException exception) {
            System.err.println("[Veyl-Hitbox] Could not load config: " + exception.getMessage());
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, "# Client-side entity bounding-box expansion\n"
                    + "enabled=" + enabled + "\n"
                    + "players_only=" + playersOnly + "\n"
                    + "extra_margin=" + extraMargin + "\n");
        } catch (IOException exception) {
            System.err.println("[Veyl-Hitbox] Could not save config: " + exception.getMessage());
        }
    }

    public static boolean isEnabled() { return enabled; }
    public static float getExtraMargin() { return extraMargin; }
    public static boolean affects(Entity entity) { return !playersOnly || entity instanceof Player; }
}
