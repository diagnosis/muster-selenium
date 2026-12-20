package app.safadev.muster.ui;

import app.safadev.muster.api.Actor;
import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

public class Sessions {

    public static void loginAs(Actor actor) {
        WebDriver driver = DriverManager.get();
        driver.get(Config.baseUrl());

        for (io.restassured.http.Cookie c : actor.cookies().getCookies()) {
            driver.manage().addCookie(new Cookie(c.getName(), c.getValue(), c.getPath()));
        }
        driver.navigate().refresh();
    }

}
