package app.safadev.muster.ui;

import app.safadev.muster.api.Types;
import app.safadev.muster.ui.pages.LoginPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class LoginUiTest extends BaseUiTest {
    @Test
    public void userLogsIn() {
        var login = new LoginPage();
        login.open();
        login.loginWith(new Types.LoginInput("safa@safa.com", "password2324S"));
        assertEquals("invalid login credentials", login.errorText());

    }
}
