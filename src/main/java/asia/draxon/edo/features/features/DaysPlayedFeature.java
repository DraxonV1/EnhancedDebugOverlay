package asia.draxon.edo.features.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class DaysPlayedFeature extends HudFeature {
    public DaysPlayedFeature() {
        super("days_played", "Days Played", "Total days played in session");
    }
    
    @Override
    public String render(MinecraftClient client) {
        long sessionTicks = EnhancedDebugOverlay.getInstance()
            .getTimeTracker().getSessionTicks();
        long days = sessionTicks / 24000;
        
        return String.format("Days Played: %d", days);
    }
}
