package asia.draxon.edo.gui;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.config.EdoConfig;
import asia.draxon.edo.config.FeatureMode;
import asia.draxon.edo.features.HudFeature;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class HudEditorScreen extends Screen {
    private final Screen parent;
    private final EdoConfig config;
    private final List<HudFeature> features;
    private List<HudFeature> enabledFeatures;
    private HudFeature draggedFeature;
    private int dragOffsetX;
    private int dragOffsetY;

    public HudEditorScreen(Screen parent) {
        super(Text.literal("HUD Editor"));
        this.parent = parent;
        this.config = EnhancedDebugOverlay.getInstance().getConfigManager().getConfig();
        this.features = new ArrayList<>(EnhancedDebugOverlay.getInstance().getFeatureRegistry().getAllFeatures());
        this.enabledFeatures = new ArrayList<>();
    }

    @Override
    protected void init() {
        this.enabledFeatures.clear();
        for (HudFeature feature : features) {
            if (config.getFeatureConfig(feature.getId()).mode == FeatureMode.ENABLED) {
                enabledFeatures.add(feature);
            }
        }
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> this.close())
                .dimensions(this.width - 100, this.height - 20, 80, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Open Config"), button -> {
            this.client.setScreen(EdoConfigScreen.create(this));
        }).dimensions(10, this.height - 20, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);

        for (HudFeature feature : enabledFeatures) {
            int x = (int) (config.getFeatureConfig(feature.getId()).x * this.width);
            int y = (int) (config.getFeatureConfig(feature.getId()).y * this.height);
            context.drawTextWithShadow(this.textRenderer, feature.getDisplayName(), x, y, 0xFFFFFF);
        }

        if (draggedFeature != null) {
            int x = mouseX - dragOffsetX;
            int y = mouseY - dragOffsetY;
            context.drawTextWithShadow(this.textRenderer, draggedFeature.getDisplayName(), x, y, 0xFFFFFF);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (HudFeature feature : enabledFeatures) {
                int x = (int) (config.getFeatureConfig(feature.getId()).x * this.width);
                int y = (int) (config.getFeatureConfig(feature.getId()).y * this.height);
                int width = this.textRenderer.getWidth(feature.getDisplayName());
                int height = this.textRenderer.fontHeight;
                if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
                    draggedFeature = feature;
                    dragOffsetX = (int) (mouseX - x);
                    dragOffsetY = (int) (mouseY - y);
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (draggedFeature != null && button == 0) {
            double x = (mouseX - dragOffsetX) / this.width;
            double y = (mouseY - dragOffsetY) / this.height;
            config.getFeatureConfig(draggedFeature.getId()).x = (float) x;
            config.getFeatureConfig(draggedFeature.getId()).y = (float) y;
            draggedFeature = null;
            EnhancedDebugOverlay.getInstance().getConfigManager().save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void close() {
        this.client.setScreen(parent);
    }
}