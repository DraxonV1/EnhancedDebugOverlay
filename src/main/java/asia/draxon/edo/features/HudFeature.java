package asia.draxon.edo.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.config.FeatureMode;
import net.minecraft.client.MinecraftClient;

public abstract class HudFeature {
    private final String id;
    private final String displayName;
    private final String description;
    
    public HudFeature(String id, String displayName, String description) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
    }
    
    public abstract String render(MinecraftClient client);
    
    public String getId() {
        return id;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public FeatureMode getMode() {
        return EnhancedDebugOverlay.getInstance()
            .getConfigManager()
            .getConfig()
            .getFeatureConfig(id)
            .mode;
    }
    
    public int getColor() {
        return EnhancedDebugOverlay.getInstance()
            .getConfigManager()
            .getConfig()
            .getFeatureConfig(id)
            .color;
    }
    
    protected String formatDouble(double value, int decimals) {
        return String.format("%." + decimals + "f", value);
    }
    
    protected String formatMemory(long bytes) {
        if (bytes < 1024) return bytes + "B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        char pre = "KMGTPE".charAt(exp - 1);
        return String.format("%.1f%sB", bytes / Math.pow(1024, exp), pre);
    }
    
    protected String getDirectionName(float yaw) {
        yaw = (yaw % 360 + 360) % 360;
        if (yaw < 22.5 || yaw >= 337.5) return "South";
        if (yaw < 67.5) return "Southwest";
        if (yaw < 112.5) return "West";
        if (yaw < 157.5) return "Northwest";
        if (yaw < 202.5) return "North";
        if (yaw < 247.5) return "Northeast";
        if (yaw < 292.5) return "East";
        return "Southeast";
    }
}
