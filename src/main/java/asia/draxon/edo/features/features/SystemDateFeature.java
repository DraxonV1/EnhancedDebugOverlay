package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SystemDateFeature extends HudFeature {
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public SystemDateFeature() {
        super("system_date", "System Date", "Current system date");
    }
    
    @Override
    public String render(MinecraftClient client) {
        return String.format("Date: %s", 
            LocalDate.now().format(FORMATTER));
    }
}
