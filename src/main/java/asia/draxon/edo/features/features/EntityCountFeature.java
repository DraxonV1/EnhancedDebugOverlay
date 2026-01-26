package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.ChunkPos;

public class EntityCountFeature extends HudFeature {
    public EntityCountFeature() {
        super("entity_count", "Entity Count", "Entities in current chunk");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null || client.world == null) return "Entities: N/A";
        
        ChunkPos pos = new ChunkPos(camera.getBlockPos());
        int count = 0;
        
        for (Entity entity : client.world.getEntities()) {
            if (new ChunkPos(entity.getBlockPos()).equals(pos)) {
                count++;
            }
        }
        
        return String.format("Entities: %d", count);
    }
}