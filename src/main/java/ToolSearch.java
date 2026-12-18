import java.util.Locale;

public class ToolSearch {
    public static boolean matches(String name, String brand, String query) {
        String normalizedQuery = query.strip().toLowerCase(Locale.ROOT);
        if (normalizedQuery.isEmpty()) {
            return false;
        }

        return name.toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || brand.toLowerCase(Locale.ROOT).contains(normalizedQuery);
    }
}
