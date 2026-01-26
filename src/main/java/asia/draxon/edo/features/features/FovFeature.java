package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class FovFeature extends HudFeature {
    public FovFeature() {
        super("fov", "FOV", "Current field of view");
    }
    
    @Override
    public String render(MinecraftClient client) {
        double fov = client.options.getFov().getValue();
        return String.format("FOV: %.0f", fov);
    }
}
