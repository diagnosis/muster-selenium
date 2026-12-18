package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import app.safadev.muster.data.OutingBuilder;
import org.testng.Assert;
import org.testng.annotations.Test;


public class OutingDetailApiTest extends BaseApiTest {

    @Test
    public void cancelledOutingIsMarkedCancelled(){
        var host = createActor();
        var outing = host.outings().create(new OutingBuilder().hostSeats(3).maxSize(6).costPerSeatCents(250).build());
        host.outings().cancel(outing.id());

        var detail = host.outings().detail(outing.id());
        Assert.assertEquals(detail.outing().status(), Types.OutingStatus.CANCELLED);
        Assert.assertEquals(detail.seatsShort(), 0);
        Assert.assertEquals(detail.roster().size(), 0);
    }

    @Test
    public void acceptingARiderUsesASpot(){
        Types.OutingDetail detail;
        var host = createActor();
        var member = createActor();
        var outing = host.outings().create(new OutingBuilder().hostSeats(3).maxSize(6).costPerSeatCents(250).build());
        var joinReq = member.joinRequests().create(outing.id(), new Types.JoinRequestInput(Types.HikerRole.RIDER, 0, 1, null));
        detail = host.outings().detail(outing.id());
        Assert.assertEquals(detail.spotsLeft(), 2);
        Assert.assertEquals(detail.waitingCount(), 1);
        host.joinRequests().accept(joinReq.id());
        detail = host.outings().detail(outing.id());
        Assert.assertEquals(detail.spotsLeft(), 0);
        Assert.assertEquals(detail.waitingCount(), 0);
    }

    @Test
    public void requestShowsAsWaitingUntilAccepted(){
        Types.OutingDetail detail;
        var host = createActor();
        var member = createActor();
        var outing = host.outings().create(new OutingBuilder().hostSeats(2).build());
        var joinReq = member.joinRequests().create(outing.id());

        detail = member.outings().detail(outing.id());
        Assert.assertEquals(detail.myRequest().status(), Types.RequestStatus.REQUESTED);

        host.joinRequests().accept(joinReq.id());
        detail = member.outings().detail(outing.id());
        Assert.assertEquals(detail.myRequest().status(), Types.RequestStatus.ACCEPTED);
    }


}
