package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.world.LightType;

public class LightLevelFeature extends HudFeature {
    public LightLevelFeature() {
        super("light_level", "Light Level", "Current light level");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null || client.world == null) return "Light: N/A";
        
        int block = client.world.getLightLevel(LightType.BLOCK, camera.getBlockPos());
        int sky = client.world.getLightLevel(LightType.SKY, camera.getBlockPos());
        
        return String.format("Light: %d (Block: %d, Sky: %d)", 
            Math.max(block, sky), block, sky);
    }
}
