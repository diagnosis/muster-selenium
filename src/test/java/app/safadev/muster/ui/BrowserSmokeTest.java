package app.safadev.muster.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class BrowserSmokeTest extends BaseUiTest {
    @Test
    public void uiSmokeTest() {
        var driver = DriverManager.get();
        driver.get(Config.baseUrl());
        assertEquals("frontend", driver.getTitle());
    }
}
