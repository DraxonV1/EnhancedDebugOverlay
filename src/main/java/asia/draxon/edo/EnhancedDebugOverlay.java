package asia.draxon.edo;

import asia.draxon.edo.command.EdoCommand;
import asia.draxon.edo.config.ConfigManager;
import asia.draxon.edo.features.FeatureRegistry;
import asia.draxon.edo.gui.HudEditorScreen;
import asia.draxon.edo.gui.ModMenuIntegration;
import asia.draxon.edo.keybind.EdoKeyBindings;
import asia.draxon.edo.keybind.KeybindManager;
import asia.draxon.edo.util.NetworkMonitor;
import asia.draxon.edo.util.SystemMonitor;
import asia.draxon.edo.util.TimeTracker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EnhancedDebugOverlay implements ClientModInitializer {
    public static final String MOD_ID = "enhanced-debug-overlay";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static EnhancedDebugOverlay instance;

    private ConfigManager configManager;
    private FeatureRegistry featureRegistry;
    private KeybindManager keybindManager;
    private NetworkMonitor networkMonitor;
    private SystemMonitor systemMonitor;
    private TimeTracker timeTracker;
    private KeyBinding openEditorKeybind;

    @Override
    public void onInitializeClient() {
        instance = this;

        configManager = new ConfigManager();
        featureRegistry = new FeatureRegistry();
        keybindManager = new KeybindManager();
        networkMonitor = new NetworkMonitor();
        systemMonitor = new SystemMonitor();
        timeTracker = new TimeTracker();

        configManager.load();
        featureRegistry.registerAllFeatures();
        EdoKeyBindings.register();
        keybindManager.register();

        openEditorKeybind = new KeyBinding(
            "key.enhanceddebugoverlay.open_editor",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            "category.enhanceddebugoverlay.features"
        );
        KeyBindingHelper.registerKeyBinding(openEditorKeybind);

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            EdoCommand.register(dispatcher));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            networkMonitor.tick();
            systemMonitor.tick();
            timeTracker.tick();
            keybindManager.tick();

            if (openEditorKeybind.wasPressed()) {
                MinecraftClient.getInstance().setScreen(new HudEditorScreen(null));
            }
        });

        new ModMenuIntegration();
    }

    public static EnhancedDebugOverlay getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public FeatureRegistry getFeatureRegistry() {
        return featureRegistry;
    }

    public KeybindManager getKeybindManager() {
        return keybindManager;
    }

    public NetworkMonitor getNetworkMonitor() {
        return networkMonitor;
    }

    public SystemMonitor getSystemMonitor() {
        return systemMonitor;
    }

    public TimeTracker getTimeTracker() {
        return timeTracker;
    }
}