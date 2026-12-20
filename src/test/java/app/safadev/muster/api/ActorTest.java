package app.safadev.muster.api;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ActorTest extends BaseApiTest {

    @Test
    public void verifiedActorIsLoggedIn() {
        var actor = createActor();
        var me = actor.auth().me();
        assertNotNull(me.id());
        assertEquals(me.email(), actor.hiker().email());
    }

    @Test
    public void twoActorHaveSeparateSessions() {
        var actor1 = createActor();
        var actor2 = createActor();
        assertNotEquals(actor1.hiker().email(), actor2.hiker().email());
        var me1 = actor1.auth().me();
        var me2 = actor2.auth().me();
        assertNotEquals(me1.email(), me2.email());
        assertEquals(me1.email(), actor1.hiker().email());
        assertEquals(me2.email(), actor2.hiker().email());
    }

    @Test
    public void unverifiedActorIsNotLoggedIn() {
        var actor = createActor(false);
        var err = assertThrows(ApiError.class, () -> actor.auth().me());
        assertEquals(401, err.httpStatus());
    }
}