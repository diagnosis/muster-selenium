package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import app.safadev.muster.data.OutingBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class OutingDetailApiTest extends BaseApiTest {

    @Test
    public void cancelledOutingIsMarkedCancelled() {
        var host = createActor();
        var outing = host.outings().create(new OutingBuilder().hostSeats(3).maxSize(6).costPerSeatCents(250).build());
        host.outings().cancel(outing.id());

        var detail = host.outings().detail(outing.id());
        assertEquals(Types.OutingStatus.CANCELLED, detail.outing().status());
        assertEquals(0, detail.seatsShort());
        assertEquals(0, detail.roster().size());
    }

    @Test
    public void acceptingARiderUsesASpot() {
        Types.OutingDetail detail;
        var host = createActor();
        var member = createActor();
        var outing = host.outings().create(new OutingBuilder().hostSeats(3).maxSize(6).costPerSeatCents(250).build());
        var joinReq = member.joinRequests().create(outing.id(), new Types.JoinRequestInput(Types.HikerRole.RIDER, 0, 1, null));
        detail = host.outings().detail(outing.id());
        assertEquals(2, detail.spotsLeft());
        assertEquals(1, detail.waitingCount());
        host.joinRequests().accept(joinReq.id());
        detail = host.outings().detail(outing.id());
        assertEquals(0, detail.spotsLeft());
        assertEquals(0, detail.waitingCount());
    }

    @Test
    public void requestShowsAsWaitingUntilAccepted() {
        Types.OutingDetail detail;
        var host = createActor();
        var member = createActor();
        var outing = host.outings().create(new OutingBuilder().hostSeats(2).build());
        var joinReq = member.joinRequests().create(outing.id());

        detail = member.outings().detail(outing.id());
        assertEquals(Types.RequestStatus.REQUESTED, detail.myRequest().status());

        host.joinRequests().accept(joinReq.id());
        detail = member.outings().detail(outing.id());
        assertEquals(Types.RequestStatus.ACCEPTED, detail.myRequest().status());
    }


}
