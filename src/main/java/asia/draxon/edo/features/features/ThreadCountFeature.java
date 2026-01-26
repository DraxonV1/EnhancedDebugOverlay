package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class ThreadCountFeature extends HudFeature {
    public ThreadCountFeature() {
        super("thread_count", "Thread Count", "Active JVM threads");
    }
    
    @Override
    public String render(MinecraftClient client) {
        int count = Thread.activeCount();
        return String.format("Threads: %d", count);
    }
}
