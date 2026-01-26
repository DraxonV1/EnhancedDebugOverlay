package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public class BlockEntitiesCountFeature extends HudFeature {
    public BlockEntitiesCountFeature() {
        super("block_entities_count", "Block Entities Count", 
              "Block entities at targeted position");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            return "Block Entities: N/A";
        }
        
        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        boolean hasEntity = client.world.getBlockEntity(hit.getBlockPos()) != null;
        
        return String.format("Block Entities: %d", hasEntity ? 1 : 0);
    }
}
