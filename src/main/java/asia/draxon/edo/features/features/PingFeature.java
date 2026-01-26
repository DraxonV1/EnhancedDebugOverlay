package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public class PingFeature extends HudFeature {
    public PingFeature() {
        super("ping", "Ping", "Network latency to server");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.player == null || client.getNetworkHandler() == null) {
            return "Ping: N/A";
        }
        
        PlayerListEntry entry = client.getNetworkHandler()
            .getPlayerListEntry(client.player.getUuid());
        
        if (entry != null) {
            return String.format("Ping: %dms", entry.getLatency());
        }
        
        return "Ping: N/A";
    }
}
