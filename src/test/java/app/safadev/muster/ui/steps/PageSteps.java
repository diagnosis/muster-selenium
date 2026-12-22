package app.safadev.muster.ui.steps;

import app.safadev.muster.core.ui.PageRegistry;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PageSteps {
    private final World world;

    public PageSteps(World world) {
        this.world = world;
    }

    @Given("I open the {string} page")
    public void i_open_the_page(String page) {
        world.current = PageRegistry.page(page);
        world.current.open();
    }

    @When("I type {string} into {string}")
    public void i_type_into(String text, String field) {
        world.current.element(field).type(text);
    }

    @When("I click {string}")
    public void i_click(String field) {
        world.current.element(field).click();
    }

    @Then("{string} should show {string}")
    public void should_show(String field, String text) {
        world.current.element(field).shouldShow(text);
    }

    @When("I look at the {string}")
    public void i_look_at_the(String pageOrComponent) {
        world.current = PageRegistry.page(pageOrComponent);
    }

    @Then("{string} should show the hiker's name")
    public void should_show_the_hiker_s_name(String field) {
        world.current.element(field).shouldShow(world.actor.hiker().name());
    }

    @When("I open the {string} page for that outing")
    public void i_open_the_page_for_that_outing(String pageName) {
        world.current = PageRegistry.page(pageName);
        world.current.open(world.outing.id());
    }

    @Then("{string} should show the outing's title")
    public void should_show_the_outing_s_title(String field) {
        world.current.element(field).shouldShow(world.outing.title());
    }

    @Then("{string} should include the hiker's name")
    public void should_include_the_hiker_s_name(String list) {
        var name = world.actor.hiker().name();
        world.current.elements(list).waitUntilAnyContains(name);
    }

    @Then("{string} should include the hiker {string}")
    public void should_include_the_hiker(String listAlias, String label) {
        var member = world.actors.get(label);
        world.current.elements(listAlias).waitUntilAnyContains(member.hiker().name());
    }

    @When("I type the hiker's email into {string}")
    public void i_type_the_hiker_s_email_into(String fieldName) {
        var email = world.actor.hiker().email();
        var emailField = world.current.element(fieldName);
        emailField.type(email);
    }

    @When("I type the hiker's password into {string}")
    public void i_type_the_hiker_s_password_into(String fieldName) {
        var password = world.actor.password();
        var passwordField = world.current.element(fieldName);
        passwordField.type(password);
    }

    @Then("{string} should include {string}")
    public void should_include(String list, String item) {
        var els = world.current.elements(list);
        els.waitUntilAnyContains(item);
    }

    @Then("{string} should be visible")
    public void should_be_visible(String field) {
        world.current.element(field).shouldBeVisible();
    }

}
