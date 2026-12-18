package app.safadev.muster.api.clients;

import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import app.safadev.muster.data.OutingBuilder;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ConversationApiTest extends BaseApiTest {

    @Test
    public void memberMessageReachesTheOutingChat(){
        var host = createActor();
        var hiker = createActor();

        var outing = host.outings().create(new OutingBuilder().hostSeats(3).maxSize(5).build());
        var joinRequest = hiker.joinRequests().create(outing.id());
        host.joinRequests().accept(joinRequest.id());

        hiker.conversations().post(outing.conversationId(), new Types.MessageInput("hello, test"));
        var messages = host.conversations().listMessages(outing.conversationId());
        assertEquals(messages.messages().get(0).body(), "hello, test");
    }

    @Test
    public void dmStartsAsPending(){
        var host = createActor();
        var hiker = createActor();

        var outing = host.outings().create(new OutingBuilder().hostSeats(3).maxSize(5).build());
        var joinRequest = hiker.joinRequests().create(outing.id());
        host.joinRequests().accept(joinRequest.id());

        Types.ConversationResponse conv = host.conversations().startDM(hiker.hiker().id());
        assertEquals(conv.dmStatus(), Types.DMStatus.PENDING);
        hiker.conversations().acceptDM(conv.id());

        Types.DMStatus status = host.conversations().get(conv.id()).dmStatus();
        assertEquals(status, Types.DMStatus.ACCEPTED);
    }

}