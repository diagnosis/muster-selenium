package app.safadev.muster.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import app.safadev.muster.core.ui.Element;
import app.safadev.muster.ui.pages.components.Header;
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

    @Test
    public void hostAndHikerHaveSeparateBrowsers() {
        var host = createActor();
        var hiker = createActor();
        loginAs("host", host);
        var hostDriver = DriverManager.get();
        loginAs("hiker", hiker);
        var hikerDriver = DriverManager.get();

        Assert.assertNotEquals(hostDriver, hikerDriver);

        DriverManager.switchTo("host");
        DriverManager.get().get(Config.baseUrl());
        Element myOutings = new Element("My outings link", By.linkText("My outings"));
        Assert.assertEquals(myOutings.text(), "My outings");

        DriverManager.switchTo("hiker");
        DriverManager.get().get(Config.baseUrl());
        myOutings = new Element("My outings link", By.linkText("My outings"));
        Assert.assertEquals(myOutings.text(), "My outings");
    }

    @Test
    public void headerShowsTheLoggedInHikersName() {
        var header = new Header();
        var hiker = createActor();
        loginAs(hiker);
        DriverManager.get().get(Config.baseUrl());

        Assert.assertEquals(header.profileName(), hiker.hiker().name());
    }

    @Test
    public void loggingOutShowsTheLoginLink() {
        var header = new Header();
        var hiker = createActor();
        loginAs(hiker);
        DriverManager.get().get(Config.baseUrl());
        header.logOut();

        Assert.assertEquals(header.logInLinkText(), "Log in");
    }
}
