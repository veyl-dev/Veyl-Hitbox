package dev.veyl.hitbox;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public final class HitboxConfig {
    private static final Path FILE = Path.of("config", "veyl-hitbox.properties");
    private static boolean enabled = true, playersOnly = true;
    private static float extraMargin = 1.0F;
    private HitboxConfig() {}
    public static void load() {
        try {
            Files.createDirectories(FILE.getParent());
            if (!Files.exists(FILE)) { save(); return; }
            for (String line : Files.readAllLines(FILE)) {
                String[] p = line.split("=", 2); if (p.length != 2) continue;
                String k = p[0].trim(), v = p[1].trim();
                if (k.equals("enabled")) enabled = Boolean.parseBoolean(v);
                if (k.equals("players_only")) playersOnly = Boolean.parseBoolean(v);
                if (k.equals("extra_margin")) try { float configured = Float.parseFloat(v); extraMargin = configured == 0.15F ? 1.0F : Math.max(0F, Math.min(1.5F, configured)); } catch (NumberFormatException ignored) { extraMargin = 1.0F; }
            }
        } catch (IOException e) { System.err.println("[Veyl-Hitbox] Config load failed: " + e.getMessage()); }
    }
    public static void save() {
        try { Files.createDirectories(FILE.getParent()); Files.writeString(FILE, "# Client-side entity bounding-box expansion\nenabled=" + enabled + "\nplayers_only=" + playersOnly + "\nextra_margin=" + extraMargin + "\n"); }
        catch (IOException e) { System.err.println("[Veyl-Hitbox] Config save failed: " + e.getMessage()); }
    }
    public static boolean isEnabled() { return enabled; }
    public static float getExtraMargin() { return extraMargin; }
    public static boolean affects(Entity e) { return !playersOnly || e instanceof Player; }
}
