package app.safadev.muster.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import app.safadev.muster.core.ui.Element;
import app.safadev.muster.ui.pages.components.Header;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


public class LoggedInUiTest extends BaseUiTest {

    @Test
    public void userLoggedIn() {
        var hiker = createActor();
        loginAs(hiker);
        DriverManager.get().get(Config.baseUrl());
        var myOutings = new Element("My outings link", By.linkText("My outings"));
        assertEquals("My outings", myOutings.text());

    }

    @Test
    public void hostAndHikerHaveSeparateBrowsers() {
        var host = createActor();
        var hiker = createActor();
        loginAs("host", host);
        var hostDriver = DriverManager.get();
        loginAs("hiker", hiker);
        var hikerDriver = DriverManager.get();

        assertNotEquals(hostDriver, hikerDriver);

        DriverManager.switchTo("host");
        DriverManager.get().get(Config.baseUrl());
        Element myOutings = new Element("My outings link", By.linkText("My outings"));
        assertEquals("My outings", myOutings.text());

        DriverManager.switchTo("hiker");
        DriverManager.get().get(Config.baseUrl());
        myOutings = new Element("My outings link", By.linkText("My outings"));
        assertEquals("My outings", myOutings.text());
    }

    @Test
    public void headerShowsTheLoggedInHikersName() {
        var header = new Header();
        var hiker = createActor();
        loginAs(hiker);
        DriverManager.get().get(Config.baseUrl());

        assertEquals(header.profileName(), hiker.hiker().name());
    }

    @Test
    public void loggingOutShowsTheLoginLink() {
        var header = new Header();
        var hiker = createActor();
        loginAs(hiker);
        DriverManager.get().get(Config.baseUrl());
        header.logOut();

        assertEquals("Log in", header.logInLinkText());
    }
}
