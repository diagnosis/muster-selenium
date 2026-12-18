package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import app.safadev.muster.api.Types.*;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class CommentApi {
    private final RequestSpecification spec;
    public CommentApi(RequestSpecification spec){
        this.spec = spec;
    }

    public ListCommentResponse listComments(String outingId){
        var resp = given().spec(spec).when().get("/api/outings/{id}/comments", outingId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ListCommentResponse>>() {});
    }

    public OutingComment addComment(String outingId, CommentInput input){
        var resp = given().spec(spec).body(input).when().post("/api/outings/{id}/comments", outingId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<OutingComment>>() {});
    }

    public ResponseMessage deleteComment(String outingId, String commentId){
        var resp = given().spec(spec).delete("/api/outings/{outingId}/comments/{commentId}", outingId, commentId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }

    public ResponseMessage likeComment(String outingId, String commentId){
        var resp = given().spec(spec).post("/api/outings/{outingId}/comments/{commentId}/like", outingId, commentId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }

    public ResponseMessage unlikeComment(String outingId, String commentId){
        var resp = given().spec(spec).delete("/api/outings/{outingId}/comments/{commentId}/like", outingId, commentId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }


}
