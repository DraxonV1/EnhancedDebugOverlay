package asia.draxon.edo.gui;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.config.EdoConfig;
import asia.draxon.edo.config.FeatureMode;
import asia.draxon.edo.features.HudFeature;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EdoConfigScreen {
    public static Screen create(Screen parent) {
        EdoConfig config = EnhancedDebugOverlay.getInstance().getConfigManager().getConfig();
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.literal("Enhanced Debug Overlay"))
                .setSavingRunnable(() -> EnhancedDebugOverlay.getInstance().getConfigManager().save());

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        // Global Settings
        ConfigCategory globalCategory = builder.getOrCreateCategory(Text.literal("Global Settings"));

        // Default Position (String field)
        globalCategory.addEntry(entryBuilder.startStrField(Text.literal("Default Position"), config.global.defaultPosition)
                .setDefaultValue("TOP_RIGHT")
                .setSaveConsumer(val -> config.global.defaultPosition = val)
                .build());

        globalCategory.addEntry(entryBuilder.startBooleanToggle(
                        Text.literal("Actionbar Enabled"),
                        config.global.actionbarEnabled)
                .setDefaultValue(false)
                .setSaveConsumer(val -> config.global.actionbarEnabled = val)
                .build());
        globalCategory.addEntry(entryBuilder.startFloatField(
                        Text.literal("HUD Scale"),
                        config.global.hudScale)
                .setMin(0.1f).setMax(2.0f)
                .setSaveConsumer(val -> config.global.hudScale = val)
                .build());
        globalCategory.addEntry(entryBuilder.startBooleanToggle(
                        Text.literal("Background Enabled"),
                        config.global.backgroundEnabled)
                .setDefaultValue(true)
                .setSaveConsumer(val -> config.global.backgroundEnabled = val)
                .build());
        globalCategory.addEntry(entryBuilder.startFloatField(
                        Text.literal("Background Opacity"),
                        config.global.backgroundOpacity)
                .setMin(0f).setMax(1f)
                .setSaveConsumer(val -> config.global.backgroundOpacity = val)
                .build());
        globalCategory.addEntry(entryBuilder.startIntField(
                        Text.literal("Line Spacing"),
                        config.global.lineSpacing)
                .setMin(0).setMax(10)
                .setSaveConsumer(val -> config.global.lineSpacing = val)
                .build());
        globalCategory.addEntry(entryBuilder.startBooleanToggle(
                        Text.literal("Text Shadow"),
                        config.global.textShadow)
                .setDefaultValue(true)
                .setSaveConsumer(val -> config.global.textShadow = val)
                .build());

        // Features
        ConfigCategory featuresCategory = builder.getOrCreateCategory(Text.literal("Features"));
        featuresCategory.addEntry(entryBuilder.startTextDescription(
                        Text.literal("HUD Editor"))
                .build());
        featuresCategory.addEntry(entryBuilder.startTextDescription(
                        Text.literal("Click below to enable/disable features"))
                .build());

        List<HudFeature> sortedFeatures = EnhancedDebugOverlay.getInstance().getFeatureRegistry().getAllFeatures()
                .stream().sorted(Comparator.comparing(HudFeature::getDisplayName))
                .collect(Collectors.toList());

        for (HudFeature feature : sortedFeatures) {
            EdoConfig.FeatureConfig fc = config.getFeatureConfig(feature.getId());

            // Mode selector (enum)
            featuresCategory.addEntry(entryBuilder.startEnumSelector(
                            Text.literal(feature.getDisplayName() + " Mode"),
                            FeatureMode.class,
                            fc.mode)
                    .setDefaultValue(FeatureMode.DISABLED)
                    .setSaveConsumer(val -> fc.mode = val)
                    .build());

            // Position selector (string field)
            featuresCategory.addEntry(entryBuilder.startStrField(
                            Text.literal(feature.getDisplayName() + " Position"),
                            fc.position)
                    .setDefaultValue("DEFAULT")
                    .setSaveConsumer(val -> fc.position = val)
                    .build());
        }

        return builder.build();
    }
}
