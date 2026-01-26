package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public class CoordinatesFeature extends HudFeature {
    public CoordinatesFeature() {
        super("coordinates", "Coordinates", "Player XYZ coordinates");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null) return "XYZ: N/A";
        
        return String.format("XYZ: %.1f / %.1f / %.1f",
            camera.getX(), camera.getY(), camera.getZ());
    }
}
