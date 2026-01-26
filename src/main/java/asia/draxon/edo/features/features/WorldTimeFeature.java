package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class WorldTimeFeature extends HudFeature {
    public WorldTimeFeature() {
        super("world_time", "World Time", "In-game time of day");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Time: N/A";
        
        long time = client.world.getTimeOfDay() % 24000;
        int hours = (int) ((time / 1000 + 6) % 24);
        int minutes = (int) ((time % 1000) * 60 / 1000);
        
        return String.format("Time: %02d:%02d", hours, minutes);
    }
}
