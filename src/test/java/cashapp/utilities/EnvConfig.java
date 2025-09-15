package cashapp.utilities;


import io.github.cdimascio.dotenv.Dotenv;

/**
 * Environment configuration utility for loading API keys and other settings from .env file
 */
public class EnvConfig {

    private static final Dotenv dotenv;

    static {
        try {
            dotenv = Dotenv.configure()
                    .directory(".") // Look for .env in project root
                    .ignoreIfMalformed()
                    .ignoreIfMissing()
                    .load();
            System.out.println("✅ Environment configuration loaded successfully");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load .env file: " + e.getMessage(), e);
        }
    }

    /**
     * Get the X-API-KEY for OTP requests
     */
    public static String getXApiKey() {
        String apiKey = dotenv.get("X_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("X_API_KEY not found in .env file");
        }
        return apiKey;
    }

    /**
     * Get environment setting (defaults to "stg")
     */
    public static String getEnvironment() {
        return dotenv.get("ENVIRONMENT", "stg");
    }

    /**
     * Get base URL (defaults to staging Ghana)
     */
    public static String getBaseUrl() {
        return dotenv.get("BASE_URL", "https://stg-gh.cashapp.money");
    }

    /**
     * Get base URL for specific country and environment
     * @param country Country code (gh, ug, zm)
     * @param environment Environment (stg, dev)
     * @return Base URL for the specified country and environment
     */
    public static String getBaseUrl(String country, String environment) {
        String key = "baseURI_" + country.toLowerCase() + "_" + environment.toLowerCase();
        String url = dotenv.get(key);
        if (url == null || url.isEmpty()) {
            // Fallback to default staging Ghana URL
            System.out.println("⚠️  Base URL not found for " + key + ", using default");
            return "https://stg-gh.cashapp.money";
        }
        return url;
    }

    /**
     * Get staging base URL for specific country
     */
    public static String getStagingUrl(String country) {
        return getBaseUrl(country, "stg");
    }

    /**
     * Get development base URL for specific country
     */
    public static String getDevelopmentUrl(String country) {
        return getBaseUrl(country, "dev");
    }

    /**
     * Get all available base URLs
     */
    public static void printAllBaseUrls() {
        String[] countries = {"gh", "ug", "zm"};
        String[] environments = {"stg", "dev"};

        System.out.println("=== Available Base URLs ===");
        for (String country : countries) {
            for (String env : environments) {
                String url = getBaseUrl(country, env);
                System.out.println(country.toUpperCase() + " " + env.toUpperCase() + ": " + url);
            }
        }
    }

    /**
     * Check if environment variables are properly loaded
     */
    public static boolean isConfigLoaded() {
        return dotenv != null && getXApiKey() != null;
    }

    /**
     * Get a custom environment variable
     */
    public static String get(String key) {
        return dotenv.get(key);
    }

    /**
     * Get a custom environment variable with default value
     */
    public static String get(String key, String defaultValue) {
        return dotenv.get(key, defaultValue);
    }
}
