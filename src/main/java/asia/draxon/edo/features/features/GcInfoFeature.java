package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;

public class GcInfoFeature extends HudFeature {
    public GcInfoFeature() {
        super("gc_info", "GC Info", "Garbage collection statistics");
    }
    
    @Override
    public String render(MinecraftClient client) {
        long totalCollections = 0;
        long totalTime = 0;
        
        for (GarbageCollectorMXBean gc : 
             ManagementFactory.getGarbageCollectorMXBeans()) {
            totalCollections += gc.getCollectionCount();
            totalTime += gc.getCollectionTime();
        }
        
        return String.format("GC: %d runs (%dms total)", 
            totalCollections, totalTime);
    }
}
