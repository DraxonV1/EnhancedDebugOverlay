package asia.draxon.edo.features.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class PacketRateFeature extends HudFeature {
    public PacketRateFeature() {
        super("packet_rate", "Packet Rate", "Network packet rate");
    }
    
    @Override
    public String render(MinecraftClient client) {
        int sent = EnhancedDebugOverlay.getInstance()
            .getNetworkMonitor().getPacketsSentPerSecond();
        int received = EnhancedDebugOverlay.getInstance()
            .getNetworkMonitor().getPacketsReceivedPerSecond();
        
        return String.format("Packets: ↑%d ↓%d/s", sent, received);
    }
}
