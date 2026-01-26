package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class DayCountFeature extends HudFeature {
    public DayCountFeature() {
        super("day_count", "Day Count", "Current day number");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Day: N/A";
        
        long day = client.world.getTimeOfDay() / 24000;
        return String.format("Day: %d", day);
    }
}
