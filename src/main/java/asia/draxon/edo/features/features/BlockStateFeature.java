package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.Property;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.block.BlockState;

public class BlockStateFeature extends HudFeature {
    public BlockStateFeature() {
        super("block_state", "Block State", "Properties of targeted block");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            return "State: None";
        }
        
        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        BlockState state = client.world.getBlockState(hit.getBlockPos());
        
        if (state.getEntries().isEmpty()) {
            return "State: Default";
        }
        
        StringBuilder props = new StringBuilder("State: ");
        for (var entry : state.getEntries().entrySet()) {
            props.append(entry.getKey().getName())
                .append("=")
                .append(entry.getValue())
                .append(" ");
        }
        
        return props.toString().trim();
    }
}
