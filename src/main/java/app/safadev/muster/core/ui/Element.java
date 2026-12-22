package app.safadev.muster.core.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Element {
    private final String name;
    private final By locator;

    public Element(String name, By locator) {
        this.name = name;
        this.locator = locator;
    }

    public void click() {
        waiting("locate").until(ExpectedConditions.visibilityOfElementLocated(this.locator));
        waiting("click").until(ExpectedConditions.elementToBeClickable(this.locator)).click();
    }

    public void type(String text) {
        var el = waiting("locate").until(ExpectedConditions.visibilityOfElementLocated(this.locator));
        el.clear();
        el.sendKeys(text);
    }

    public String text() {
        return waiting("read text of").until(ExpectedConditions.visibilityOfElementLocated(this.locator)).getText();
    }

    public boolean isVisible() {
        var found = DriverManager.get().findElements(locator);
        return !found.isEmpty() && found.getFirst().isDisplayed();
    }

    public void waitUntilGone() {
        waiting("see disappear").until(ExpectedConditions.invisibilityOfElementLocated(this.locator));
    }

    public void shouldShow(String expected) {
        waiting("see '" + expected + "' in")
                .until(ExpectedConditions.textToBe(locator, expected));
    }

    public void shouldBeVisible() {
        waiting("see").until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebDriverWait waiting(String action) {
        var wait = new WebDriverWait(DriverManager.get(), Duration.ofSeconds(Config.timeOutSeconds()));
        wait.withMessage(() -> "Timed out trying to " + action + " '" + name + "' (" + locator + ")");
        return wait;
    }
}
