package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class FpsFeature extends HudFeature {
    public FpsFeature() {
        super("fps", "FPS", "Current frames per second");
    }
    
    @Override
    public String render(MinecraftClient client) {
        return String.format("FPS: %d", client.getCurrentFps());
    }
}
