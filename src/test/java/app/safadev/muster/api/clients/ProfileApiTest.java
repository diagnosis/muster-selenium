package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ProfileApiTest extends BaseApiTest {

    @Test
    public void profileUpdateShowsOnTheHikerCard() {
        var hiker = createActor();


        hiker.auth().updateProfile(new Types.UpdateProfileInput(null, null, "Renton", "Weekend hiker", null));

        var card = hiker.hikers().card(hiker.hiker().id());
        assertEquals("Weekend hiker", card.bio());
        assertEquals("Renton", card.homeArea());
    }
}
