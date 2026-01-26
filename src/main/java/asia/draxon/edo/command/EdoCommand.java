package asia.draxon.edo.command;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.config.ConfigManager;
import asia.draxon.edo.config.FeatureMode;
import asia.draxon.edo.features.HudFeature;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;

import java.util.concurrent.CompletableFuture;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public class EdoCommand {

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(
            literal("edo")
                .then(literal("enable")
                    .then(argument("feature", StringArgumentType.word())
                        .suggests(EdoCommand::suggestFeatures)
                        .executes(EdoCommand::enableFeature)))
                .then(literal("disable")
                    .then(argument("feature", StringArgumentType.word())
                        .suggests(EdoCommand::suggestFeatures)
                        .executes(EdoCommand::disableFeature)))
                .then(literal("list")
                    .executes(EdoCommand::listFeatures))
                .then(literal("reset")
                    .executes(EdoCommand::resetConfig))
        );
    }

    private static CompletableFuture<Suggestions> suggestFeatures(
            CommandContext<FabricClientCommandSource> context,
            SuggestionsBuilder builder) {

        for (String id : EnhancedDebugOverlay.getInstance()
                .getFeatureRegistry()
                .getFeatureIds()) {
            builder.suggest(id);
        }

        return builder.buildFuture();
    }

    private static int enableFeature(CommandContext<FabricClientCommandSource> context) {
        String featureId = StringArgumentType.getString(context, "feature");
        ConfigManager configManager = EnhancedDebugOverlay.getInstance().getConfigManager();

        HudFeature feature = EnhancedDebugOverlay.getInstance()
            .getFeatureRegistry()
            .getFeature(featureId);

        if (feature == null) {
            context.getSource().sendError(Text.literal("Unknown feature: " + featureId));
            return 0;
        }

        if (!configManager.canEnableFeature()) {
            context.getSource().sendError(
                Text.literal("Maximum of 10 enabled features reached"));
            return 0;
        }

        configManager.setFeatureMode(featureId, FeatureMode.ENABLED);
        context.getSource().sendFeedback(
            Text.literal("Enabled feature: " + feature.getDisplayName()));

        return 1;
    }

    private static int disableFeature(CommandContext<FabricClientCommandSource> context) {
        String featureId = StringArgumentType.getString(context, "feature");
        ConfigManager configManager = EnhancedDebugOverlay.getInstance().getConfigManager();

        HudFeature feature = EnhancedDebugOverlay.getInstance()
            .getFeatureRegistry()
            .getFeature(featureId);

        if (feature == null) {
            context.getSource().sendError(Text.literal("Unknown feature: " + featureId));
            return 0;
        }

        configManager.setFeatureMode(featureId, FeatureMode.DISABLED);
        context.getSource().sendFeedback(
            Text.literal("Disabled feature: " + feature.getDisplayName()));

        return 1;
    }

    private static int listFeatures(CommandContext<FabricClientCommandSource> context) {
        context.getSource().sendFeedback(Text.literal("=== EDO Features ==="));

        ConfigManager configManager = EnhancedDebugOverlay.getInstance().getConfigManager();

        for (HudFeature feature : EnhancedDebugOverlay.getInstance()
                .getFeatureRegistry()
                .getAllFeatures()) {

            FeatureMode mode = configManager.getConfig()
                .getFeatureConfig(feature.getId()).mode;

            String status = switch (mode) {
                case ENABLED -> "§a[ENABLED]";
                case KEYBIND -> "§e[KEYBIND]";
                case DISABLED -> "§7[DISABLED]";
            };

            context.getSource().sendFeedback(
                Text.literal(status + " " + feature.getDisplayName() +
                            " - " + feature.getDescription()));
        }

        return 1;
    }

    private static int resetConfig(CommandContext<FabricClientCommandSource> context) {
        ConfigManager configManager = EnhancedDebugOverlay.getInstance().getConfigManager();

        for (String featureId : EnhancedDebugOverlay.getInstance()
                .getFeatureRegistry()
                .getFeatureIds()) {
            configManager.setFeatureMode(featureId, FeatureMode.DISABLED);
        }

        context.getSource().sendFeedback(
            Text.literal("Reset all features to DISABLED"));

        return 1;
    }
}
