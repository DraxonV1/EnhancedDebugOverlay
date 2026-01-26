package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class EntityHealthFeature extends HudFeature {
    public EntityHealthFeature() {
        super("entity_health", "Entity Health", "Health of targeted entity");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.ENTITY) {
            return "Health: N/A";
        }
        
        EntityHitResult hit = (EntityHitResult) client.crosshairTarget;
        Entity entity = hit.getEntity();
        
        if (entity instanceof LivingEntity living) {
            return String.format("Health: %.1f/%.1f", 
                living.getHealth(), living.getMaxHealth());
        }
        
        return "Health: N/A";
    }
}
