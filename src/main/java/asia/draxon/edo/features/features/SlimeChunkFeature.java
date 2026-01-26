package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.ChunkPos;

import java.util.Random;

public class SlimeChunkFeature extends HudFeature {
    public SlimeChunkFeature() {
        super("slime_chunk", "Slime Chunk", "Whether current chunk spawns slimes");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null || client.world == null) return "Slime: N/A";
        
        ChunkPos pos = new ChunkPos(camera.getBlockPos());
        
        // Use a fixed seed for demonstration - in real implementation
        // you'd need to access the actual world seed through other means
        long seed = 0L;
        
        Random random = new Random(
            seed +
            (long) (pos.x * pos.x * 0x4c1906) +
            (long) (pos.x * 0x5ac0db) +
            (long) (pos.z * pos.z) * 0x4307a7L +
            (long) (pos.z * 0x5f24f) ^ 0x3ad8025fL
        );
        
        boolean isSlimeChunk = random.nextInt(10) == 0;
        return String.format("Slime Chunk: %s (approx)", isSlimeChunk ? "Yes" : "No");
    }
}