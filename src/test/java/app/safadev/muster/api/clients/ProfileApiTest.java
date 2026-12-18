package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProfileApiTest extends BaseApiTest {

    @Test
    public void profileUpdateShowsOnTheHikerCard(){
        var hiker = createActor();


        hiker.auth().updateProfile(new Types.UpdateProfileInput(null, null, "Renton", "Weekend hiker", null));

        var card = hiker.hikers().card(hiker.hiker().id());
        Assert.assertEquals(card.bio(), "Weekend hiker");
        Assert.assertEquals(card.homeArea(), "Renton");
    }
}
