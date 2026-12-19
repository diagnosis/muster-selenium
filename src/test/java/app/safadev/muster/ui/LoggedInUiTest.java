package app.safadev.muster.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import app.safadev.muster.core.ui.Element;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoggedInUiTest extends BaseUiTest {

    @Test
    public void userLoggedIn() {
        var hiker = createActor();
        loginAs(hiker);
        DriverManager.get().get(Config.baseUrl());
        var myOutings = new Element("My outings link", By.linkText("My outings"));
        Assert.assertEquals(myOutings.text(), "My outings");

    }
}
