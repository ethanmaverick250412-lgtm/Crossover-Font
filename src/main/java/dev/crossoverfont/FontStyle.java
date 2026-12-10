package dev.crossoverfont;

public enum FontStyle {
    VANILLA("Vanilla"),
    RANKED("Ranked"),
    ROYAL("Royal"),
    INFERNO("Inferno"),
    FROSTBITE("Frostbite"),
    RUNIC("Runic"),
    CYBER("Cyber"),
    GOTHIC("Gothic");

    private final String displayName;

    FontStyle(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }

    public static FontStyle fromId(String id) {
        if (id == null) return VANILLA;
        try {
            return valueOf(id.toUpperCase(java.util.Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            return VANILLA;
        }
    }
}
