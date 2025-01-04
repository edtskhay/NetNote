package client.utils;

import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

public class LanguageUtils {

    private final String bundleName;
    private Locale locale;
    private ResourceBundle bundle;


    public LanguageUtils(){
        this.bundleName = "language";
        this.locale = Locale.getDefault();
        this.bundle = ResourceBundle.getBundle(this.bundleName, this.locale);
    }

    public void swapLanguage(Locale locale){
        this.locale = locale;
        this.bundle = ResourceBundle.getBundle(this.bundleName, this.locale);
        System.out.println("Language swapped to " + locale.getLanguage());
    }

    public Locale getLocale() {
        return locale;
    }

    public ResourceBundle getBundle() {
        return bundle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LanguageUtils that = (LanguageUtils) o;
        return Objects.equals(bundleName, that.bundleName) && Objects.equals(locale, that.locale) && Objects.equals(bundle, that.bundle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bundleName, locale, bundle);
    }
}
