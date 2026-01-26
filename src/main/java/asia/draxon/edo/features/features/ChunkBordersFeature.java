package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public class ChunkBordersFeature extends HudFeature {
    public ChunkBordersFeature() {
        super("chunk_borders", "Chunk Borders", "Distance to chunk borders");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null) return "Borders: N/A";
        
        int x = camera.getBlockPos().getX() & 15;
        int z = camera.getBlockPos().getZ() & 15;
        
        int minX = Math.min(x, 15 - x);
        int minZ = Math.min(z, 15 - z);
        
        return String.format("Chunk Borders: X=%d Z=%d", minX, minZ);
    }
}
