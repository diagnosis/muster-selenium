package app.safadev.muster.api.clients;

import app.safadev.muster.api.ApiError;
import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CommentApiTest extends BaseApiTest {

    @Test
    public void hostCommentAppearsInTheList() {
        var host = createActor();
        var outing = host.outings().create();
        var comment = host.comments().addComment(outing.id(), new Types.CommentInput("Bring umbrella", null));

        var resp = host.comments().listComments(outing.id());
        var list = resp.comments();
        assertEquals(1, list.size());
        assertEquals(list.getFirst().authorName(), host.hiker().name());
    }

    @Test
    public void strangerCanNeitherReadNorComment() {
        var host = createActor();
        var stranger = createActor();
        var outing = host.outings().create();

        host.comments().addComment(outing.id(), new Types.CommentInput("Yay!", null));
        ApiError err = assertThrows(ApiError.class, () -> stranger.comments().listComments(outing.id()));
        assertEquals(403, err.httpStatus());

        err = assertThrows(ApiError.class, () -> stranger.comments().addComment(outing.id(), new Types.CommentInput("Hello", null)));
        assertEquals(403, err.httpStatus());
    }
}