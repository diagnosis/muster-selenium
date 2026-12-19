package app.safadev.muster.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserSmokeTest extends BaseUiTest {
    @Test
    public void uiSmokeTest(){
        var driver = DriverManager.get();
        driver.get(Config.baseUrl());
        Assert.assertEquals(driver.getTitle(), "frontend");
    }
}
