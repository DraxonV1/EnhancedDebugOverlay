package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public class TileEntityCountFeature extends HudFeature {

    public TileEntityCountFeature() {
        super(
            "tile_entity_count",
            "Tile Entity Count",
            "Block entities in current chunk"
        );
    }

    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Tile Entities: N/A";

        Entity camera = client.getCameraEntity();
        if (camera == null) return "Tile Entities: N/A";

        ChunkPos chunkPos = new ChunkPos(camera.getBlockPos());
        WorldChunk chunk = client.world.getChunk(chunkPos.x, chunkPos.z);

        if (chunk == null) {
            return "Tile Entities: N/A";
        }

        int count = 0;

        int minY = client.world.getBottomY();
        int maxY = minY + client.world.getDimension().height() - 1;

        for (BlockPos pos : BlockPos.iterate(
                chunkPos.getStartX(), minY, chunkPos.getStartZ(),
                chunkPos.getEndX(),   maxY, chunkPos.getEndZ()
        )) {
            if (client.world.getBlockEntity(pos) != null) {
                count++;
            }
        }

        return "Tile Entities: " + count;
    }
}
