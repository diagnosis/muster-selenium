package app.safadev.muster.ui.pages;

import app.safadev.muster.api.Types;
import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import app.safadev.muster.core.ui.Element;
import org.openqa.selenium.By;

public class LoginPage {
    private final Element email;
    private final Element password;
    private final Element submit;
    private final Element alert;

    public LoginPage() {
        this.email = new Element("Email", By.cssSelector("input[type='email']"));
        this.password = new Element("Password", By.cssSelector("input[type='password']"));
        this.submit = new Element("Log In button", By.cssSelector("button[type='submit']"));
        this.alert = new Element("Error alert", By.cssSelector("[role='alert']"));
    }

    public void open() {
        DriverManager.get().get(Config.baseUrl() + "/login");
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
