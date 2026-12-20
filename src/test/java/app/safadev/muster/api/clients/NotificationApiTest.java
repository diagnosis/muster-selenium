package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class NotificationApiTest extends BaseApiTest {

    @Test
    public void hostIsNotifiedOfAJoinRequest() {
        var host = createActor();
        var member = createActor();
        var outing = host.outings().create();
        var joinRequest = member.joinRequests().create(outing.id());

        var notifs = host.notifications().list(new Types.ListNotificationsParams(2, 0));
        var notif = notifs.notifications().getFirst();
        assertEquals("join_request_created", notif.kind());
    }
}