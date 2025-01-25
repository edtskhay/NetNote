package client.objects;

public class LanguageItem {
    private final String languageCode;
    private final String label;
    private final String iconPath;

    public LanguageItem(String languageCode, String label, String iconPath) {
        this.languageCode = languageCode;
        this.label = label;
        this.iconPath = iconPath;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public String getLabel() {
        return label;
    }

    public String getIconPath() {
        return iconPath;
    }
}