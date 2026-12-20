package app.safadev.muster.ui;

import app.safadev.muster.api.Actor;
import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.core.DriverManager;
import org.junit.jupiter.api.AfterEach;


public class BaseUiTest extends BaseApiTest {

    protected void loginAs(Actor actor) {
        Sessions.loginAs(actor);
    }

    protected void loginAs(String session, Actor actor) {
        DriverManager.switchTo(session);
        loginAs(actor);
    }

    @AfterEach
    public void closeBrowser() {
        DriverManager.quitAll();
    }
}
