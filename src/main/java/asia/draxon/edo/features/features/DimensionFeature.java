package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;

public class DimensionFeature extends HudFeature {
    public DimensionFeature() {
        super("dimension", "Dimension", "Current dimension");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Dimension: N/A";
        
        RegistryKey<World> dimension = client.world.getRegistryKey();
        String dimName;
        
        if (dimension == World.OVERWORLD) dimName = "Overworld";
        else if (dimension == World.NETHER) dimName = "Nether";
        else if (dimension == World.END) dimName = "The End";
        else dimName = dimension.getValue().toString();
        
        return String.format("Dimension: %s", dimName);
    }
}
