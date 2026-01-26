package asia.draxon.edo.mixin;

import asia.draxon.edo.EnhancedDebugOverlay;
import asia.draxon.edo.render.HudRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Shadow @Final private MinecraftClient client;
    
    private final HudRenderer edoRenderer = new HudRenderer();
    
    @Inject(method = "render", at = @At("TAIL"))
    private void onRender(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        // Check if F3 debug screen is open
        if (this.client.getDebugHud().shouldShowDebugHud()) return;
        
        try {
            edoRenderer.render(context, this.client);
        } catch (Exception e) {
            EnhancedDebugOverlay.LOGGER.error("Error rendering EDO HUD", e);
        }
    }
}