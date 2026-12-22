package app.safadev.muster.ui.steps;

import io.cucumber.java.en.Given;

public class JoinRequestSteps {
    private final World world;

    public JoinRequestSteps(World world) {
        this.world = world;
    }

    @Given("{string} has requested to join as a rider")
    public void has_requested_to_join_as_a_rider(String name) {
        var actor = world.actor(name);
        var jr = actor.joinRequests().create(world.outing.id());
        world.joinRequests.put(name, jr);
    }

    @Given("{string} has accepted the request of {string}")
    public void has_accepted_the_request(String host, String member) {
        var hostActor = world.actor(host);
        hostActor.joinRequests().accept(world.joinRequest(member).id());
    }

}
