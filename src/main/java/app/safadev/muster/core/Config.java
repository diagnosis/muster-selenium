package app.safadev.muster.core;

import io.github.cdimascio.dotenv.Dotenv;

public final class Config {
    private static final Dotenv ENV = Dotenv.configure().ignoreIfMissing().load();

    private Config() {
    }

    public static String apiUrl() {
        return ENV.get("API_URL", "http://localhost:8088");
    }

    public static String dbURL() {
        String url = ENV.get("DATABASE_URL");
        if (url == null || url.isBlank()) {
            throw new IllegalStateException("DATABASE_URL is not set");
        }
        return url;
    }

    public static String baseUrl() {
        return ENV.get("BASE_URL", "http://localhost:5173");
    }

    public static Browser browser() {
        return Browser.valueOf(ENV.get("BROWSER", "chrome").toUpperCase());
    }

    public static boolean headless() {
        return Boolean.parseBoolean(ENV.get("HEADLESS", "false"));
    }

    public static int timeOutSeconds(){
        return Integer.parseInt(ENV.get("TIMEOUT_SECONDS", "10"));
    }

    public static String pagesPackage() {
        return ENV.get("PAGES_PACKAGE", "app.safadev.muster.ui.pages");
    }
}
