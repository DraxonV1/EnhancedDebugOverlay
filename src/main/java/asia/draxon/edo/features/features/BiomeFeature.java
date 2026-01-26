package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;

public class BiomeFeature extends HudFeature {
    public BiomeFeature() {
        super("biome", "Biome", "Current biome");
    }
    
    @Override
    public String render(MinecraftClient client) {
        Entity camera = client.getCameraEntity();
        if (camera == null || client.world == null) return "Biome: N/A";
        
        RegistryEntry<Biome> biome = client.world.getBiome(camera.getBlockPos());
        String biomeName = biome.getIdAsString().replace("minecraft:", "");
        biomeName = biomeName.replace("_", " ");
        biomeName = Character.toUpperCase(biomeName.charAt(0)) + biomeName.substring(1);
        
        return String.format("Biome: %s", biomeName);
    }
}
