package asia.draxon.edo.config;

import asia.draxon.edo.EnhancedDebugOverlay;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path configPath;
    private EdoConfig config;

    public ConfigManager() {
        this.configPath = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("enhanceddebugoverlay.json");
        this.config = new EdoConfig();
    }

    public void load() {
        if (Files.exists(configPath)) {
            try {
                String json = Files.readString(configPath);
                config = GSON.fromJson(json, EdoConfig.class);
                EnhancedDebugOverlay.LOGGER.info("Configuration loaded");
            } catch (IOException e) {
                EnhancedDebugOverlay.LOGGER.error("Failed to load configuration", e);
            }
        } else {
            save();
        }
    }

    public void save() {
        try {
            Files.createDirectories(configPath.getParent());
            String json = GSON.toJson(config);
            Files.writeString(configPath, json);
        } catch (IOException e) {
            EnhancedDebugOverlay.LOGGER.error("Failed to save configuration", e);
        }
    }

    public EdoConfig getConfig() {
        return config;
    }

    public int getEnabledFeaturesCount() {
        return (int) config.features.values().stream()
            .filter(f -> f.mode == FeatureMode.ENABLED)
            .count();
    }

    public boolean canEnableFeature() {
        return getEnabledFeaturesCount() < 10;
    }

    public void setFeatureMode(String featureId, FeatureMode mode) {
        config.getFeatureConfig(featureId).mode = mode;
        save();
    }

    public void setFeatureColor(String featureId, int color) {
        config.getFeatureConfig(featureId).color = color;
        save();
    }

    public void setFeaturePosition(String featureId, String position) {
        config.getFeatureConfig(featureId).position = position;
        save();
    }
}