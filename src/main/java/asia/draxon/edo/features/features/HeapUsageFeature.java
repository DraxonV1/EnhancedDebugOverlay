package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;

public class HeapUsageFeature extends HudFeature {
    public HeapUsageFeature() {
        super("heap_usage", "Heap Usage", "JVM heap memory usage");
    }
    
    @Override
    public String render(MinecraftClient client) {
        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        long used = memoryBean.getHeapMemoryUsage().getUsed();
        long max = memoryBean.getHeapMemoryUsage().getMax();
        
        return String.format("Heap: %s / %s", 
            formatMemory(used), formatMemory(max));
    }
}
