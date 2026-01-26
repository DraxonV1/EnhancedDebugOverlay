package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class WeatherFeature extends HudFeature {
    public WeatherFeature() {
        super("weather", "Weather", "Current weather state");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.world == null) return "Weather: N/A";
        
        if (client.world.isThundering()) {
            return "Weather: Thundering";
        } else if (client.world.isRaining()) {
            return "Weather: Raining";
        }
        
        return "Weather: Clear";
    }
}
