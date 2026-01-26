package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class EntityNbtFeature extends HudFeature {
    public EntityNbtFeature() {
        super("entity_nbt", "Entity NBT", "NBT data summary of targeted entity");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.ENTITY) {
            return "NBT: None";
        }
        
        EntityHitResult hit = (EntityHitResult) client.crosshairTarget;
        Entity entity = hit.getEntity();
        
        NbtCompound nbt = new NbtCompound();
        entity.writeNbt(nbt);
        
        return String.format("NBT: %d tags", nbt.getKeys().size());
    }
}
