package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class TargetedEntityFeature extends HudFeature {
    public TargetedEntityFeature() {
        super("targeted_entity", "Targeted Entity", "Entity you're looking at");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.ENTITY) {
            return "Entity: None";
        }
        
        EntityHitResult hit = (EntityHitResult) client.crosshairTarget;
        Entity entity = hit.getEntity();
        String name = entity.getType().getName().getString();
        
        return String.format("Entity: %s", name);
    }
}
