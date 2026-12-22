package app.safadev.muster.ui.steps;

import app.safadev.muster.api.Actor;
import app.safadev.muster.api.Types.JoinRequest;
import app.safadev.muster.api.Types.Outing;
import app.safadev.muster.core.ui.Page;

import java.util.HashMap;
import java.util.Map;

public class World {
    public final Map<String, Actor> actors = new HashMap<>();
    public final Map<String, JoinRequest> joinRequests = new HashMap<>();
    public Page current;
    public Actor actor;
    public Outing outing;

    public Actor actor(String label) {
        Actor found = actors.get(label);
        if (found == null) {
            throw new IllegalArgumentException(
                    "No hiker labelled '" + label + "' in this scenario. Known: " + actors.keySet());
        }
        return found;
    }

    public JoinRequest joinRequest(String hiker) {
        JoinRequest found = joinRequests.get(hiker);
        if (found == null) {
            throw new IllegalArgumentException(
                    "No join request from '" + hiker + "' in this scenario. Requests exist for: " + joinRequests.keySet());
        }
        return found;
    }
}
