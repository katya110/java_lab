import java.util.Locale;

public class NameNormalizer {
    private final Locale fixedLocale;

    public NameNormalizer(Locale fixedLocale) {
        this.fixedLocale = fixedLocale;
    }

    public String normalize(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        return input.strip()
                    .replaceAll("\\s+", " ")
                    .toLowerCase(fixedLocale);
    }
}
