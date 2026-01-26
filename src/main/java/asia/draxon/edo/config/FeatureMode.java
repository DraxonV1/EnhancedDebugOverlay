package asia.draxon.edo.config;

public enum FeatureMode {
    ENABLED,
    DISABLED,
    KEYBIND;
    
    public static FeatureMode fromString(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (IllegalArgumentException e) {
            return DISABLED;
        }
    }
}
