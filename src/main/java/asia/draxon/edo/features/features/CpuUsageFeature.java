package asia.draxon.edo.features.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class CpuUsageFeature extends HudFeature {
    public CpuUsageFeature() {
        super("cpu_usage", "CPU Usage", "Current CPU usage percentage");
    }
    
    @Override
    public String render(MinecraftClient client) {
        double usage = EnhancedDebugOverlay.getInstance()
            .getSystemMonitor().getCpuUsage();
        
        return String.format("CPU: %.1f%%", usage * 100);
    }
}
