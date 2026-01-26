package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import java.io.File;

public class DiskStorageFeature extends HudFeature {
    public DiskStorageFeature() {
        super("disk", "Disk Storage", "Available disk space");
    }
    
    @Override
    public String render(MinecraftClient client) {
        File root = new File("/");
        long free = root.getFreeSpace();
        long total = root.getTotalSpace();
        
        return String.format("Disk: %s / %s free",
            formatMemory(free), formatMemory(total));
    }
}
