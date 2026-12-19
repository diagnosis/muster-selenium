package app.safadev.muster.ui.pages;

import app.safadev.muster.api.Types;
import app.safadev.muster.core.ui.Alias;
import app.safadev.muster.core.ui.Element;
import app.safadev.muster.core.ui.FindBy;
import app.safadev.muster.core.ui.Page;

@Alias("Login")
public class LoginPage extends Page {

    @Alias("Email")
    @FindBy(css = "input[type='email']")
    private Element email;

    @Alias("Password")
    @FindBy(css = "input[type='password']")
    private Element password;

    @Alias("Log In")
    @FindBy(css = "button[type='submit']")
    private Element submit;

    @Alias("Error")
    @FindBy(css = "[role='alert']")
    private Element alert;

    public void open() {
        open("/login");
    }

    public void loginWith(Types.LoginInput input) {
        email.type(input.email());
        password.type(input.password());
        submit.click();
    }

    public String errorText() {
        return alert.text();
    }
}
