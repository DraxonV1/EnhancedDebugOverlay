package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SystemTimeFeature extends HudFeature {
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("HH:mm:ss");
    
    public SystemTimeFeature() {
        super("system_time", "System Time", "Current system time");
    }
    
    @Override
    public String render(MinecraftClient client) {
        return String.format("System Time: %s", 
            LocalTime.now().format(FORMATTER));
    }
}
