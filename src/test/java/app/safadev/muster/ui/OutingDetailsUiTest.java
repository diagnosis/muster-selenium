package app.safadev.muster.ui;

import app.safadev.muster.ui.pages.OutingDetailsPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class OutingDetailsUiTest extends BaseUiTest {

    @Test
    public void hikerSeesTheOutingTheHostCreated() {
        var host = createActor();
        var hiker = createActor();

        var outing = host.outings().create();
        loginAs(hiker);
        var details = new OutingDetailsPage();
        details.open(outing.id());

        assertEquals(details.destination(), outing.destination());
        assertEquals(details.meetingPoint(), outing.meetLabel());
        assertEquals(details.title(), outing.title());
    }


}