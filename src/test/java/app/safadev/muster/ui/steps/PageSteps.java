package app.safadev.muster.ui.steps;

import app.safadev.muster.core.ui.PageRegistry;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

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
        Assertions.assertEquals(text, world.current.element(field).text());
    }

    @When("I look at the {string}")
    public void i_look_at_the(String pageOrComponent) {
        world.current = PageRegistry.page(pageOrComponent);
    }

    @Then("{string} should show the hiker's name")
    public void should_show_the_hiker_s_name(String field) {
        var text = world.current.element(field).text();
        Assertions.assertEquals(world.actor.hiker().name(), text);
    }

    @When("I open the {string} page for that outing")
    public void i_open_the_page_for_that_outing(String pageName) {
        world.current = PageRegistry.page(pageName);
        world.current.open(world.outing.id());
    }

    @Then("{string} should show the outing's title")
    public void should_show_the_outing_s_title(String field) {
        var title = world.current.element(field).text();
        Assertions.assertEquals(world.outing.title(), title);
    }

    @Then("{string} should include the hiker's name")
    public void should_include_the_hiker_s_name(String list) {
        var members = world.current.elements(list).texts();
        boolean found = members.stream().anyMatch(row -> row.contains(world.actor.hiker().name()));
        Assertions.assertTrue(found);
    }

    @Then("{string} should include the hiker {string}")
    public void should_include_the_hiker(String listAlias, String label) {
        var member = world.actors.get(label);
        world.current.elements(listAlias).waitUntilAnyContains(member.hiker().name());
    }

}
