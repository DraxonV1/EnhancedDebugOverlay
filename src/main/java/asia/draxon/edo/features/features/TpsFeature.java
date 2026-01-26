package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class TpsFeature extends HudFeature {
    private static final float EXPECTED_TPS = 20.0f;
    private long lastTickTime = 0;
    private float currentTps = 20.0f;
    
    public TpsFeature() {
        super("tps", "TPS", "Server ticks per second");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.getServer() != null) {
            long currentTime = System.nanoTime();
            if (lastTickTime > 0) {
                long diff = currentTime - lastTickTime;
                float mspt = diff / 1_000_000f;
                currentTps = Math.min(EXPECTED_TPS, 1000.0f / mspt);
            }
            lastTickTime = currentTime;
            return String.format("TPS: %.1f", currentTps);
        }
        return "TPS: N/A";
    }
}