package asia.draxon.edo.features.features;

import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;

public class SimulationDistanceFeature extends HudFeature {
    public SimulationDistanceFeature() {
        super("simulation_distance", "Simulation Distance", "Current simulation distance");
    }
    
    @Override
    public String render(MinecraftClient client) {
        int distance = client.options.getSimulationDistance().getValue();
        return String.format("Simulation: %d chunks", distance);
    }
}