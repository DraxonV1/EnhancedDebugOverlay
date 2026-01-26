package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;

public class EntityOnBlockFeature extends HudFeature {
    public EntityOnBlockFeature() {
        super("entity_on_block", "Entity On Block", 
              "Entities on targeted block");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            return "On Block: N/A";
        }
        
        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        Box box = new Box(hit.getBlockPos()).expand(0.5);
        
        int count = client.world.getEntitiesByClass(
            net.minecraft.entity.Entity.class, box, e -> true).size();
        
        return String.format("On Block: %d entities", count);
    }
}
