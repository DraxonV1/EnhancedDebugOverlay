package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;

public class NetherCoordsFeature extends HudFeature {
    public NetherCoordsFeature() {
        super("nether_coords", "Nether Coords", "Converted nether/overworld coordinates");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null || client.world == null) return "Nether: N/A";
        
        RegistryKey<World> dimension = client.world.getRegistryKey();
        double x = camera.getX();
        double z = camera.getZ();
        
        if (dimension == World.OVERWORLD) {
            return String.format("Nether: %.1f / %.1f", x / 8, z / 8);
        } else if (dimension == World.NETHER) {
            return String.format("Overworld: %.1f / %.1f", x * 8, z * 8);
        }
        
        return "Nether: N/A";
    }
}
