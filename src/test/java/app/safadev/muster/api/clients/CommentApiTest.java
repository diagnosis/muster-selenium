package app.safadev.muster.api.clients;

import app.safadev.muster.api.ApiError;
import app.safadev.muster.api.BaseApiTest;
import app.safadev.muster.api.Types;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CommentApiTest extends BaseApiTest {

    @Test
    public void hostCommentAppearsInTheList(){
        var host = createActor();
        var outing = host.outings().create();
        var comment = host.comments().addComment(outing.id(), new Types.CommentInput("Bring umbrella", null));

        var resp = host.comments().listComments(outing.id());
        var list = resp.comments();
        Assert.assertEquals(list.size(), 1);
        Assert.assertEquals(list.getFirst().authorName(), host.hiker().name());
    }

    @Test
    public void strangerCanNeitherReadNorComment(){
        var host = createActor();
        var stranger = createActor();
        var outing = host.outings().create();

        host.comments().addComment(outing.id(), new Types.CommentInput("Yay!", null));
        ApiError err = expectThrows(ApiError.class, ()->stranger.comments().listComments(outing.id()));
        Assert.assertEquals(err.httpStatus(), 403);

        err = expectThrows(ApiError.class, ()->stranger.comments().addComment(outing.id(), new Types.CommentInput("Hello", null)));
        Assert.assertEquals(err.httpStatus(), 403);
    }
}