package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public class TargetedBlockFeature extends HudFeature {
    public TargetedBlockFeature() {
        super("targeted_block", "Targeted Block", "Block you're looking at");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            return "Target: None";
        }
        
        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        String blockId = client.world.getBlockState(hit.getBlockPos())
            .getBlock().getTranslationKey();
        blockId = blockId.replace("block.minecraft.", "");
        
        return String.format("Target: %s", blockId);
    }
}
