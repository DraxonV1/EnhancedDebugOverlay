package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.GameMode;

public class GameModeFeature extends HudFeature {
    public GameModeFeature() {
        super("gamemode", "Game Mode", "Current game mode");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.interactionManager == null) return "Mode: N/A";
        
        GameMode mode = client.interactionManager.getCurrentGameMode();
        String modeName = switch (mode) {
            case SURVIVAL -> "Survival";
            case CREATIVE -> "Creative";
            case ADVENTURE -> "Adventure";
            case SPECTATOR -> "Spectator";
        };
        
        return String.format("Mode: %s", modeName);
    }
}