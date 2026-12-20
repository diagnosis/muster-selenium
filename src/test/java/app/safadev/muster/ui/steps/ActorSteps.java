package app.safadev.muster.ui.steps;

import app.safadev.muster.api.Actor;
import app.safadev.muster.core.Config;
import app.safadev.muster.data.Db;
import app.safadev.muster.ui.Sessions;
import io.cucumber.java.en.Given;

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
}
