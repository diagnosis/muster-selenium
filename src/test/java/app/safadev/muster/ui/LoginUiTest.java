package app.safadev.muster.ui;

import app.safadev.muster.api.Types;
import app.safadev.muster.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginUiTest extends BaseUiTest {
    @Test
    public void userLogsIn() {
        var login = new LoginPage();
        login.open();
        login.loginWith(new Types.LoginInput("safa@safa.com", "password2324S"));
        Assert.assertEquals(login.errorText(), "invalid login credentials");

    }
}
