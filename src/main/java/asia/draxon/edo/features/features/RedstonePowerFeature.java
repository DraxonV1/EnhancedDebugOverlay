package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public class RedstonePowerFeature extends HudFeature {
    public RedstonePowerFeature() {
        super("redstone_power", "Redstone Power", 
              "Redstone power level at targeted block");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.crosshairTarget == null || 
            client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
            return "Redstone: N/A";
        }
        
        BlockHitResult hit = (BlockHitResult) client.crosshairTarget;
        int power = client.world.getReceivedRedstonePower(hit.getBlockPos());
        
        return String.format("Redstone: %d", power);
    }
}
