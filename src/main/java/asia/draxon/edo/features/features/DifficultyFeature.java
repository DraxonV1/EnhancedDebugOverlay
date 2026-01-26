package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.Difficulty;

public class DifficultyFeature extends HudFeature {
    public DifficultyFeature() {
        super("difficulty", "Difficulty", "Current game difficulty");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Difficulty: N/A";
        
        Difficulty diff = client.world.getDifficulty();
        return String.format("Difficulty: %s", diff.getName());
    }
}