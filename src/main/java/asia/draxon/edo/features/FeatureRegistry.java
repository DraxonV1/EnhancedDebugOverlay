package asia.draxon.edo.features;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.features.*;
import java.util.*;

public class FeatureRegistry {
    private final Map<String, HudFeature> features = new LinkedHashMap<>();
    
    public void registerAllFeatures() {
        register(new FpsFeature());
        register(new TpsFeature());
        register(new MemoryFeature());
        register(new DiskStorageFeature());
        register(new CoordinatesFeature());
        register(new NetherCoordsFeature());
        register(new ChunkPosFeature());
        register(new ChunkBordersFeature());
        register(new BiomeFeature());
        register(new DimensionFeature());
        register(new WorldTimeFeature());
        register(new DayCountFeature());
        register(new DaysPlayedFeature());
        register(new WeatherFeature());
        register(new MoonPhaseFeature());
        register(new LightLevelFeature());
        register(new SlimeChunkFeature());
        register(new ServerBrandFeature());
        register(new PingFeature());
        register(new PacketRateFeature());
        register(new PlayerSpeedFeature());
        register(new FacingDirectionFeature());
        register(new TargetedBlockFeature());
        register(new BlockStateFeature());
        register(new BlockHardnessFeature());
        register(new BlockEntitiesCountFeature());
        register(new TargetedEntityFeature());
        register(new EntityHealthFeature());
        register(new EntityNbtFeature());
        register(new TargetedPlayerFeature());
        register(new EntityCountFeature());
        register(new EntityOnBlockFeature());
        register(new TileEntityCountFeature());
        register(new RedstonePowerFeature());
        register(new CpuUsageFeature());
        register(new ThreadCountFeature());
        register(new HeapUsageFeature());
        register(new GcInfoFeature());
        register(new SystemTimeFeature());
        register(new SystemDateFeature());
        register(new ClientUptimeFeature());
        register(new SessionDurationFeature());
        register(new ServerUptimeFeature());
        register(new DifficultyFeature());
        register(new GameModeFeature());
        register(new FovFeature());
        register(new RenderDistanceFeature());
        register(new SimulationDistanceFeature());
        
        EnhancedDebugOverlay.LOGGER.info("Registered {} HUD features", features.size());
    }
    
    private void register(HudFeature feature) {
        features.put(feature.getId(), feature);
    }
    
    public HudFeature getFeature(String id) {
        return features.get(id);
    }
    
    public Collection<HudFeature> getAllFeatures() {
        return features.values();
    }
    
    public List<String> getFeatureIds() {
        return new ArrayList<>(features.keySet());
    }
}
