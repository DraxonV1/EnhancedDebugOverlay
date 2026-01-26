package asia.draxon.edo.keybind;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.features.HudFeature;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EdoKeyBindings {
    public static final String CATEGORY = "category.enhanceddebugoverlay.features";
    private static final Map<String, KeyBinding> FEATURE_KEYBINDS = new HashMap<>();

    public static void register() {
        List<HudFeature> sorted = EnhancedDebugOverlay.getInstance()
                .getFeatureRegistry()
                .getAllFeatures()
                .stream()
                .sorted(Comparator.comparing(HudFeature::getDisplayName))
                .toList();

        for (HudFeature feature : sorted) {
            KeyBinding binding = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                    "key.enhanceddebugoverlay." + feature.getId(),
                    InputUtil.Type.KEYSYM,
                    InputUtil.UNKNOWN_KEY.getCode(),
                    CATEGORY
                )
            );
            FEATURE_KEYBINDS.put(feature.getId(), binding);
        }
    }

    public static KeyBinding get(String featureId) {
        return FEATURE_KEYBINDS.get(featureId);
    }
}
