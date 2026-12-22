package app.safadev.muster.ui.pages;

import app.safadev.muster.core.ui.*;

@SuppressWarnings("unused")
@Path("/outings/new")
@Alias("Create outing")
public class CreateOutingPage extends Page {

    @Alias("Heading")
    @FindBy(css = "h1#create-outing-heading")
    private Element heading;

    @Alias("Title")
    @FindBy(xpath = "//label[starts-with(normalize-space(),'Title')]/input")
    private Element title;

    @Alias("Destination")
    @FindBy(xpath = "//label[starts-with(normalize-space(),'Destination')]/input")
    private Element destination;

    @Alias("Meet label")
    @FindBy(xpath = "//label[starts-with(normalize-space(),'Meet label')]/input")
    private Element meetLabel;

    @Alias("Starts at")
    @FindBy(xpath = "//label[starts-with(normalize-space(),'Starts at')]/input")
    private Element startsAt;

    @Alias("Easy")
    @FindBy(xpath = "//fieldset[legend='Difficulty']//label[normalize-space()='Easy']")
    private Element easy;

    @Alias("Relaxed")
    @FindBy(xpath = "//fieldset[legend='Pace']//label[normalize-space()='Relaxed']")
    private Element relaxed;

    @Alias("Submit")
    @FindBy(css = "form[aria-labelledby='create-outing-heading'] button[type='submit']")
    private Element submit;
}
