package asia.draxon.edo.keybind;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.config.FeatureMode;
import asia.draxon.edo.gui.HudEditorScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;

import java.util.HashMap;
import java.util.Map;

public class KeybindManager {
    private final Map<String, Boolean> keybindStates = new HashMap<>();

    public void register() {
        for (String featureId : EnhancedDebugOverlay.getInstance().getFeatureRegistry().getFeatureIds()) {
            keybindStates.put(featureId, false);
        }
    }

    public void tick() {
        for (String featureId : EnhancedDebugOverlay.getInstance().getFeatureRegistry().getFeatureIds()) {
            KeyBinding keybind = EdoKeyBindings.get(featureId);
            if (keybind != null) {
                boolean isPressed = keybind.isPressed();
                keybindStates.put(featureId, isPressed);
            }
        }
    }

    public boolean shouldRenderFeature(String featureId) {
        var config = EnhancedDebugOverlay.getInstance().getConfigManager().getConfig().getFeatureConfig(featureId);
        return config.mode == FeatureMode.KEYBIND && keybindStates.getOrDefault(featureId, false);
    }
}