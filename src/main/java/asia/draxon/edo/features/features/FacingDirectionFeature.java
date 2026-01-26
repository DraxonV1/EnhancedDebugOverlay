package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public class FacingDirectionFeature extends HudFeature {
    public FacingDirectionFeature() {
        super("facing", "Facing Direction", "Current facing direction");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null) return "Facing: N/A";
        
        float yaw = camera.getYaw();
        float pitch = camera.getPitch();
        String direction = getDirectionName(yaw);
        
        return String.format("Facing: %s (%.1f° / %.1f°)", 
            direction, yaw, pitch);
    }
}
