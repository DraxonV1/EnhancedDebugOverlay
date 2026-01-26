package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class ServerBrandFeature extends HudFeature {
    public ServerBrandFeature() {
        super("server_brand", "Server Brand", "Server software brand");
    }
    
    @Override
    public String render(MinecraftClient client) {
        if (client.getNetworkHandler() == null) return "Server: N/A";
        
        String brand = client.getNetworkHandler().getBrand();
        if (brand == null || brand.isEmpty()) brand = "Unknown";
        
        return String.format("Server: %s", brand);
    }
}