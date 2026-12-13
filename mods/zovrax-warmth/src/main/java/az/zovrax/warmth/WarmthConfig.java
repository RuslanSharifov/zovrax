package az.zovrax.warmth;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class WarmthConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("zovrax-warmth.properties");
    private static final Properties VALUES = new Properties();
    public static double campfire = 3.0, furnace = 2.0, lava = 2.0, magma = 2.0;
    public static double candle = 1.0, torch = 1.0, lantern = 1.0, facingDot = 0.25;

    private WarmthConfig() {}

    public static void load() {
        VALUES.setProperty("campfireDistance", "3.0");
        VALUES.setProperty("furnaceDistance", "2.0");
        VALUES.setProperty("lavaDistance", "2.0");
        VALUES.setProperty("magmaDistance", "2.0");
        VALUES.setProperty("candleDistance", "1.0");
        VALUES.setProperty("torchDistance", "1.0");
        VALUES.setProperty("lanternDistance", "1.0");
        VALUES.setProperty("minimumFacingDot", "0.25");
        try {
            if (Files.exists(FILE)) {
                Properties saved = new Properties();
                try (InputStream input = Files.newInputStream(FILE)) { saved.load(input); }
                VALUES.putAll(saved);
            }
            campfire = number("campfireDistance", 3.0, 0.0, 8.0);
            furnace = number("furnaceDistance", 2.0, 0.0, 8.0);
            lava = number("lavaDistance", 2.0, 0.0, 8.0);
            magma = number("magmaDistance", 2.0, 0.0, 8.0);
            candle = number("candleDistance", 1.0, 0.0, 8.0);
            torch = number("torchDistance", 1.0, 0.0, 8.0);
            lantern = number("lanternDistance", 1.0, 0.0, 8.0);
            facingDot = number("minimumFacingDot", 0.25, -1.0, 1.0);
            try (OutputStream output = Files.newOutputStream(FILE)) {
                VALUES.store(output, "Zovrax Warmth distances (blocks)");
            }
        } catch (IOException exception) {
            System.err.println("[Zovrax Warmth] Could not load config: " + exception.getMessage());
        }
    }

    private static double number(String key, double fallback, double min, double max) {
        try {
            double value = Double.parseDouble(VALUES.getProperty(key, Double.toString(fallback)));
            return Math.max(min, Math.min(max, value));
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
