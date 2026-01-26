package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class TargetedPlayerFeature extends HudFeature {
    public TargetedPlayerFeature() {
        super("targeted_player", "Targeted Player", "Player you're looking at");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.ENTITY) {
            return "Player: None";
        }
        
        EntityHitResult hit = (EntityHitResult) client.crosshairTarget;
        Entity entity = hit.getEntity();
        
        if (entity instanceof AbstractClientPlayerEntity player) {
            return String.format("Player: %s", player.getName().getString());
        }
        
        return "Player: None";
    }
}
