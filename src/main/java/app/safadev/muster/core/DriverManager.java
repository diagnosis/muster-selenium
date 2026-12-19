package app.safadev.muster.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {
    private static final ThreadLocal<Map<String, WebDriver>> SESSIONS = ThreadLocal.withInitial(HashMap::new);
    private static final ThreadLocal<String> CURRENT = ThreadLocal.withInitial(() -> "default");

    private DriverManager() {
    }

    public static WebDriver get() {
        return SESSIONS.get().computeIfAbsent(CURRENT.get(), name -> create());
    }

    public static void switchTo(String name) {
        CURRENT.set(name);
    }

    public static void quitAll() {
        for (WebDriver driver : SESSIONS.get().values()) {
            driver.quit();
        }
        CURRENT.remove();
        SESSIONS.remove();
    }

    public static WebDriver create() {
        return switch (Config.browser()) {
            case Browser.CHROME -> {
                ChromeOptions opt = new ChromeOptions();
                if (Config.headless()) opt.addArguments("--headless=new");
                yield new ChromeDriver(opt);
            }
            case Browser.FIREFOX -> {
                FirefoxOptions options = new FirefoxOptions();
                if (Config.headless()) options.addArguments("-headless");
                yield new FirefoxDriver(options);
            }
        };
    }
}
