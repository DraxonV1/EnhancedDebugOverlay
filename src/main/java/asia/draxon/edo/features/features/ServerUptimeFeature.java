package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class ServerUptimeFeature extends HudFeature {
    public ServerUptimeFeature() {
        super("server_uptime", "Server Uptime", 
              "Server uptime (integrated only)");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.getServer() != null) {
            long ticks = client.getServer().getTicks();
            long seconds = ticks / 20;
            
            long hours = seconds / 3600;
            long minutes = (seconds % 3600) / 60;
            long secs = seconds % 60;
            
            return String.format("Server: %02d:%02d:%02d", 
                hours, minutes, secs);
        }
        
        return "Server: N/A";
    }
}
