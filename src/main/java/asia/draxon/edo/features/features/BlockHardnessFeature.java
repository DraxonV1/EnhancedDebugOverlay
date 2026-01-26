package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public class BlockHardnessFeature extends HudFeature {
    public BlockHardnessFeature() {
        super("block_hardness", "Block Hardness", "Hardness of targeted block");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            return "Hardness: N/A";
        }
        
        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        float hardness = client.world.getBlockState(hit.getBlockPos())
            .getHardness(client.world, hit.getBlockPos());
        
        if (hardness < 0) {
            return "Hardness: Unbreakable";
        }
        
        return String.format("Hardness: %.1f", hardness);
    }
}
