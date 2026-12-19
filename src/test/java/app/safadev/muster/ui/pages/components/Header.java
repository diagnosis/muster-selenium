package app.safadev.muster.ui.pages.components;

import app.safadev.muster.core.ui.Alias;
import app.safadev.muster.core.ui.Element;
import app.safadev.muster.core.ui.FindBy;
import app.safadev.muster.core.ui.Page;

@Alias("Header")
public class Header extends Page {

    @Alias("My Outings")
    @FindBy(linkText = "My outings")
    private Element myOutings;

    @Alias("Create outing")
    @FindBy(linkText = "Create outing")
    private Element createOuting;

    @Alias("Profile name")
    @FindBy(css = "span[class*='profileName']")
    private Element profileName;

    @Alias("Log out")
    @FindBy(xpath = "//button[normalize-space()='Log out']")
    private Element logOut;

    @Alias("Log in")
    @FindBy(linkText = "Log in")
    private Element logIn;

    public String profileName(){
        return profileName.text();
    }

    public void logOut(){
        logOut.click();
    }

    public String logInLinkText(){
        return logIn.text();
    }
}
