package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class RenderDistanceFeature extends HudFeature {
    public RenderDistanceFeature() {
        super("render_distance", "Render Distance", "Current render distance");
    }
    
    @Override
    public String render(MinecraftClient client) {
        int distance = client.options.getViewDistance().getValue();
        return String.format("Render: %d chunks", distance);
    }
}
