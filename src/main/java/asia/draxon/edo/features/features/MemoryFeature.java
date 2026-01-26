package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class MemoryFeature extends HudFeature {
    public MemoryFeature() {
        super("memory", "Memory", "JVM memory usage");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Runtime runtime = Runtime.getRuntime();
        long used = runtime.totalMemory() - runtime.freeMemory();
        long max = runtime.maxMemory();
        
        return String.format("Memory: %s / %s (%.1f%%)",
            formatMemory(used), formatMemory(max), (used * 100.0 / max));
    }
}
