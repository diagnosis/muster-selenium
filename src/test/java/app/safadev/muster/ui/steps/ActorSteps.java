package app.safadev.muster.ui.steps;

import app.safadev.muster.api.Actor;
import app.safadev.muster.api.Types.Difficulty;
import app.safadev.muster.api.Types.Pace;
import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;
import app.safadev.muster.data.Db;
import app.safadev.muster.data.OutingBuilder;
import app.safadev.muster.ui.Sessions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en_old.Ac;

import java.util.Map;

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

    @Given("the hiker has created an outing")
    public void the_hiker_has_created_an_outing() {
        world.outing = world.actor.outings().create();
    }

    @Given("the hiker has created an outing with:")
    public void the_hiker_has_created_an_outing_with(Map<String, String> fields) {
        OutingBuilder builder = new OutingBuilder();
        for (Map.Entry<String, String> field : fields.entrySet()) {
            String value = field.getValue();
            switch (field.getKey()) {
                case "max_size" -> builder.maxSize(Integer.parseInt(value));
                case "host_seats" -> builder.hostSeats(Integer.parseInt(value));
                case "title" -> builder.title(value);
                case "difficulty" -> builder.difficulty(Difficulty.valueOf(value.toUpperCase()));
                case "pace" -> builder.pace(Pace.valueOf(value.toUpperCase()));
                case "destination" -> builder.destination(value);
                case "cost_per_seat_cents" -> builder.costPerSeatCents(Integer.parseInt(value));
                case "meet_label" -> builder.meetLabel(value);
                case "starts_at" -> builder.startsAt(value);
                case "ends_at" -> builder.endsAt(value);
                default -> throw new IllegalArgumentException("Unknown outing field '" + field.getKey() + "'");
            }
        }
        world.outing = world.actor.outings().create(builder.build());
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


