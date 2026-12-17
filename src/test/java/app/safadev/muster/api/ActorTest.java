package app.safadev.muster.api;

import app.safadev.muster.core.Config;
import app.safadev.muster.data.Db;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ActorTest {
    private static final String API_URL = Config.apiUrl();
    private Db db;

    @BeforeClass
    public void setup(){
        db = new Db(Config.dbURL());
    }

    @Test
    public void verifiedActorIsLoggedIn(){
        var actor = Actor.create(db);
        var me = actor.auth().me();
        assertNotNull(me.id());
        assertEquals(me.email(), actor.hiker().email());
    }

    @Test
    public void twoActorHaveSeparateSessions(){
        var actor1 = Actor.create(db);
        var actor2 = Actor.create(db);
        assertNotEquals(actor1.hiker().email(), actor2.hiker().email());
        var me1 = actor1.auth().me();
        var me2 = actor2.auth().me();
        assertNotEquals(me1.email(), me2.email());
        assertEquals(me1.email(), actor1.hiker().email());
        assertEquals(me2.email(), actor2.hiker().email());
    }

    @Test
    public void unverifiedActorIsNotLoggedIn(){
        var actor = Actor.create(db, false);
        var err =  expectThrows(ApiError.class, () -> actor.auth().me());
        assertEquals(err.httpStatus(), 401);
    }
}