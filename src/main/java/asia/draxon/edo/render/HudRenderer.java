package asia.draxon.edo.render;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.config.EdoConfig;
import asia.draxon.edo.config.FeatureMode;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;

import java.util.ArrayList;
import java.util.List;

public class HudRenderer {
    private static final int PADDING = 4;
    private static final int LINE_HEIGHT = 12;
    private static final int ACTIONBAR_Y = 0; // Will be calculated based on screen height

    public void render(DrawContext context, MinecraftClient client) {
        if (client.getDebugHud().shouldShowDebugHud()) return;

        EdoConfig config = EnhancedDebugOverlay.getInstance().getConfigManager().getConfig();
        TextRenderer textRenderer = client.textRenderer;

        List<RenderLine> enabledFeatures = new ArrayList<>();
        List<RenderLine> keybindFeatures = new ArrayList<>();
        List<RenderLine> actionbarFeatures = new ArrayList<>();

        // Collect all features
        for (HudFeature feature : EnhancedDebugOverlay.getInstance().getFeatureRegistry().getAllFeatures()) {
            EdoConfig.FeatureConfig fc = config.getFeatureConfig(feature.getId());
            try {
                String renderText = feature.render(client);
                int color = fc.color;

                // Determine position based on mode and config
                String position = fc.position.equals("DEFAULT") ? config.global.defaultPosition : fc.position;

                if (fc.mode == FeatureMode.ENABLED) {
                    int x = calculateX(position, context.getScaledWindowWidth(), textRenderer, renderText);
                    int y = calculateY(position, context.getScaledWindowHeight(), enabledFeatures.size(), LINE_HEIGHT);
                    enabledFeatures.add(new RenderLine(renderText, color, x, y, feature.getId()));
                }

                if (EnhancedDebugOverlay.getInstance().getKeybindManager().shouldRenderFeature(feature.getId())) {
                    int x, y;
                    if (config.global.actionbarEnabled && position.equals("ACTIONBAR")) {
                        x = context.getScaledWindowWidth() / 2;
                        y = context.getScaledWindowHeight() - 20 - (actionbarFeatures.size() * LINE_HEIGHT);
                        actionbarFeatures.add(new RenderLine(renderText, color, x, y, feature.getId()));
                    } else {
                        x = calculateX(position, context.getScaledWindowWidth(), textRenderer, renderText);
                        y = context.getScaledWindowHeight() / 2;
                        keybindFeatures.add(new RenderLine(renderText, color, x, y, feature.getId()));
                    }
                }
            } catch (Exception e) {
                EnhancedDebugOverlay.LOGGER.error("HUD render error: " + feature.getId(), e);
            }
        }

        // Render features
        for (RenderLine line : enabledFeatures) {
            drawLine(context, textRenderer, line, config);
        }

        for (RenderLine line : keybindFeatures) {
            drawLine(context, textRenderer, line, config);
        }

        // Render actionbar features at the bottom
        for (RenderLine line : actionbarFeatures) {
            drawLine(context, textRenderer, line, config);
        }
    }

    private int calculateX(String position, int windowWidth, TextRenderer textRenderer, String text) {
        int textWidth = textRenderer.getWidth(text);
        return switch (position) {
            case "TOP_RIGHT", "BOTTOM_RIGHT" -> windowWidth - textWidth - PADDING;
            case "CENTER" -> windowWidth / 2 - textWidth / 2;
            default -> PADDING; // TOP_LEFT
        };
    }

    private int calculateY(String position, int windowHeight, int lineCount, int lineHeight) {
        return switch (position) {
            case "BOTTOM_RIGHT", "BOTTOM_LEFT" -> windowHeight - (lineCount + 1) * lineHeight - PADDING;
            case "CENTER" -> windowHeight / 2 - lineHeight / 2;
            case "ACTIONBAR" -> windowHeight - 20 - (lineCount * lineHeight);
            default -> PADDING + lineCount * lineHeight; // TOP_LEFT/TOP_RIGHT
        };
    }

    private void drawLine(DrawContext ctx, TextRenderer tr, RenderLine line, EdoConfig config) {
        if (config.global.backgroundEnabled) {
            int bg = ((int)(config.global.backgroundOpacity * 255) << 24);
            ctx.fill(line.x - 2, line.y - 2,
                    line.x + tr.getWidth(line.text) + 2,
                    line.y + tr.fontHeight + 2, bg);
        }
        ctx.drawText(tr, line.text, line.x, line.y, line.color, config.global.textShadow);
    }

    private record RenderLine(String text, int color, int x, int y, String featureId) {}
}
