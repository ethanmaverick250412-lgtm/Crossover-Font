package dev.crossoverfont;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class FontPreferences {
    private static final Path CONFIG = FabricLoader.getInstance()
        .getConfigDir().resolve("crossover-font.properties");

    private static FontStyle selected = FontStyle.VANILLA;

    private FontPreferences() {}

    public static FontStyle getSelected() {
        return selected;
    }

    public static void setSelected(FontStyle style) {
        selected = style == null ? FontStyle.VANILLA : style;
        save();
    }

    public static void load() {
        if (!Files.exists(CONFIG)) return;

        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(CONFIG)) {
            properties.load(reader);
            selected = FontStyle.fromId(properties.getProperty("style", "VANILLA"));
        } catch (IOException exception) {
            System.err.println("[Crossover Font] Could not read config: " + exception.getMessage());
            selected = FontStyle.VANILLA;
        }
    }

    private static void save() {
        Properties properties = new Properties();
        properties.setProperty("style", selected.name());

        try {
            Files.createDirectories(CONFIG.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG)) {
                properties.store(writer, "Crossover Font client preferences");
            }
        } catch (IOException exception) {
            System.err.println("[Crossover Font] Could not save config: " + exception.getMessage());
        }
    }
}
