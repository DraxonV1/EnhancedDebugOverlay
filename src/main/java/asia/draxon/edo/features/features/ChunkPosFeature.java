package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.ChunkPos;

public class ChunkPosFeature extends HudFeature {
    public ChunkPosFeature() {
        super("chunk_pos", "Chunk Position", "Current chunk coordinates");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null) return "Chunk: N/A";
        
        ChunkPos pos = new ChunkPos(camera.getBlockPos());
        return String.format("Chunk: %d %d (in chunk: %d %d %d)",
            pos.x, pos.z,
            camera.getBlockPos().getX() & 15,
            camera.getBlockPos().getY(),
            camera.getBlockPos().getZ() & 15);
    }
}
