package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.data.OutingBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OutingApiTest extends BaseApiTest {


    @Test
    public void hostCreatesAnOuting() {
        var host = createActor();
        var outing = host.outings().create();
        assertEquals(host.hiker().id(), outing.hostId());
    }

    @Test
    public void outingKeepsOverrides() {
        var host = createActor();
        var outing = host.outings().create(new OutingBuilder().maxSize(4).hostSeats(4).build());
        assertEquals(4, outing.hostSeats());
        assertEquals(4, outing.maxSize());

    }

}
