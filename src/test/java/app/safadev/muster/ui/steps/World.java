package app.safadev.muster.ui.steps;

import app.safadev.muster.api.Actor;
import app.safadev.muster.api.Types.Outing;
import app.safadev.muster.core.ui.Page;

import java.util.HashMap;
import java.util.Map;

public class World {
    public final Map<String, Actor> actors = new HashMap<>();
    public Page current;
    public Actor actor;
    public Outing outing;
}
