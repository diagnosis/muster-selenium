package app.safadev.muster.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverManager {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver get() {
        var current = DRIVER.get();
        if (current == null) {
            current = create();
            DRIVER.set(current);
        }
        return current;
    }

    public static void quit() {
        WebDriver driver = DRIVER.get();
        ;
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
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
