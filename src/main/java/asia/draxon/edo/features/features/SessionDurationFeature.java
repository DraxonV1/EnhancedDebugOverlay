package asia.draxon.edo.features.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class SessionDurationFeature extends HudFeature {
    public SessionDurationFeature() {
        super("session_duration", "Session Duration", 
              "Time in current world session");
    }
    
    @Override
    public String render(MinecraftClient client) {
        long duration = EnhancedDebugOverlay.getInstance()
            .getTimeTracker().getSessionDuration();
        
        long hours = duration / 3600000;
        long minutes = (duration % 3600000) / 60000;
        long seconds = (duration % 60000) / 1000;
        
        return String.format("Session: %02d:%02d:%02d", 
            hours, minutes, seconds);
    }
}
