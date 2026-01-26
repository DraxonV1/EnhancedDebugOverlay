package asia.draxon.edo.features.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class ClientUptimeFeature extends HudFeature {
    public ClientUptimeFeature() {
        super("client_uptime", "Client Uptime", "Time since client started");
    }
    
    @Override
    public String render(MinecraftClient client) {
        long uptime = EnhancedDebugOverlay.getInstance()
            .getTimeTracker().getClientUptime();
        
        long hours = uptime / 3600000;
        long minutes = (uptime % 3600000) / 60000;
        long seconds = (uptime % 60000) / 1000;
        
        return String.format("Uptime: %02d:%02d:%02d", hours, minutes, seconds);
    }
}
