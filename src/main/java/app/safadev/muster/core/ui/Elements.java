package app.safadev.muster.core.ui;

import app.safadev.muster.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Elements {
    final private String name;
    final private By locator;

    public Elements(String name, By locator) {
        this.name = name;
        this.locator = locator;
    }

    public int count() {
        return DriverManager.get().findElements(locator).size();
    }

    public List<String> texts() {
        var els = waiting("read texts of").until(ExpectedConditions.visibilityOfAllElementsLocatedBy(this.locator));
        return els.stream().map(WebElement::getText).toList();
    }

    public void waitUntilAnyContains(String text) {
        waiting("find '" + text + "' in")
                .ignoring(StaleElementReferenceException.class)
                .until(driver -> driver.findElements(locator).stream()
                        .anyMatch(el -> el.getText().contains(text)));
    }

    private WebDriverWait waiting(String action) {
        var wait = new WebDriverWait(DriverManager.get(), Duration.ofSeconds(10));
        wait.withMessage(() -> "Timed out trying to " + action + " '" + name + "' (" + locator + ")");
        return wait;
    }

}
