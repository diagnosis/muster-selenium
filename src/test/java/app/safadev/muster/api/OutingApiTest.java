package app.safadev.muster.api;

import app.safadev.muster.core.Config;
import app.safadev.muster.data.Db;
import app.safadev.muster.data.OutingBuilder;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class OutingApiTest extends BaseApiTest {


    @Test
    public void hostCreatesAnOuting(){
        var host = createActor();
        var outing = host.outings().create();
        assertEquals(host.hiker().id(), outing.hostId());
    }

    @Test
    public void outingKeepsOverrides(){
        var host = createActor();
        var outing = host.outings().create(new OutingBuilder().maxSize(4).hostSeats(4).build());
        assertEquals(outing.hostSeats(), 4);
        assertEquals(outing.maxSize(), 4);

    }

}
