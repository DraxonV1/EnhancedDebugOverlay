package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class PlayerSpeedFeature extends HudFeature {
    private Vec3d lastPos = Vec3d.ZERO;
    private double speed = 0;
    
    public PlayerSpeedFeature() {
        super("player_speed", "Player Speed", "Current movement speed");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null) return "Speed: N/A";
        
        Vec3d currentPos = camera.getPos();
        Vec3d delta = currentPos.subtract(lastPos);
        speed = Math.sqrt(delta.x * delta.x + delta.z * delta.z) * 20;
        lastPos = currentPos;
        
        return String.format("Speed: %.2f m/s", speed);
    }
}
