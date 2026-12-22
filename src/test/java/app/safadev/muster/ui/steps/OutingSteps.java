package app.safadev.muster.ui.steps;

import app.safadev.muster.api.Types;
import app.safadev.muster.data.OutingBuilder;
import io.cucumber.java.en.Given;

import java.util.Map;

public class OutingSteps {
    private final World world;

    public OutingSteps(World world) {
        this.world = world;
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
                case "difficulty" -> builder.difficulty(Types.Difficulty.valueOf(value.toUpperCase()));
                case "pace" -> builder.pace(Types.Pace.valueOf(value.toUpperCase()));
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
}
