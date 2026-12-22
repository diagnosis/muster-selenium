package app.safadev.muster.ui.steps;

import app.safadev.muster.api.Actor;
import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import app.safadev.muster.data.Db;
import app.safadev.muster.ui.Sessions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class ActorSteps {
    private static final Db DB = new Db(Config.dbURL());
    private final World world;

    public ActorSteps(World world) {
        this.world = world;
    }

    @Given("a verified hiker is logged in")
    public void a_verified_hiker_is_logged_in() {
        Actor actor = Actor.create(DB);
        Sessions.loginAs(actor);
        world.actor = actor;
    }
    @Given("a verified hiker exists")
    public void a_verified_hiker_exists() {
        world.actor = Actor.create(DB);
    }


    @Given("a verified hiker {string} is logged in")
    public void a_verified_hiker_is_logged_in(String name) {
        if (world.actors.containsKey(name)) {
            throw new IllegalArgumentException("A hiker labelled '" + name + "' already exists in this scenario");
        }
        DriverManager.switchTo(name);
        Actor actor = Actor.create(DB);
        Sessions.loginAs(actor);
        world.actors.put(name, actor);
        world.actor = actor;
    }

    @When("I switch to {string}")
    public void i_switch_to(String name) {
        Actor found = world.actors.get(name);
        if (found == null) {
            throw new IllegalArgumentException(
                    "No hiker labelled '" + name + "' in this scenario. Known: " + world.actors.keySet());
        }
        world.actor = found;
        DriverManager.switchTo(name);
    }

}


