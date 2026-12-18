package app.safadev.muster.api.clients;

import app.safadev.muster.api.ApiError;
import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class JoinRequestApiTest extends BaseApiTest {

    @Test
    public void hikerRequestsToJoin(){
        var host = createActor();
        var hiker = createActor();
        var outing = host.outings().create();

        var request = hiker.joinRequests().create(outing.id());

        assertEquals(request.hikerId(), hiker.hiker().id());
        assertEquals(request.status(), Types.RequestStatus.REQUESTED);
        assertEquals(request.role(), Types.HikerRole.RIDER);
    }

    @Test
    public void hostAcceptsARequest(){
        var host = createActor();
        var hiker = createActor();
        var outing = host.outings().create();

        var request = hiker.joinRequests().create(outing.id());
        var message = host.joinRequests().accept(request.id());
        assertEquals(message.message(), "join request accepted successfully");
    }

    @Test
    public void onlyHostCanAcceptARequest(){
        var host = createActor();
        var hiker = createActor();
        var member = createActor();
        var outing = host.outings().create();

        var memberReq = member.joinRequests().create(outing.id());
        host.joinRequests().accept(memberReq.id());

        var request = hiker.joinRequests().create(outing.id());
        var err = expectThrows(ApiError.class, ()-> member.joinRequests().accept(request.id()));
        assertEquals(err.httpStatus(), 403);
    }

}