package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class MoonPhaseFeature extends HudFeature {
    private static final String[] PHASES = {
        "Full Moon", "Waning Gibbous", "Last Quarter", "Waning Crescent",
        "New Moon", "Waxing Crescent", "First Quarter", "Waxing Gibbous"
    };
    
    public MoonPhaseFeature() {
        super("moon_phase", "Moon Phase", "Current moon phase");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Moon: N/A";
        
        int phase = client.world.getMoonPhase();
        return String.format("Moon: %s", PHASES[phase]);
    }
}
