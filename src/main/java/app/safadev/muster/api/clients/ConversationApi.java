package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import app.safadev.muster.api.Types.*;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class ConversationApi {
    private final RequestSpecification spec;
    public ConversationApi(RequestSpecification spec){
        this.spec = spec;
    }

    public ConversationResponse startDM(String hikerId){
        var resp = given().spec(spec).body(Map.of("hiker_id", hikerId))
                .when().post("/api/dms");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ConversationResponse>>() {});
    }

    public void acceptDM(String conversationId){
        var resp = given().spec(spec).when().post("/api/conversations/{id}/accept", conversationId);
        Http.assertOk(resp);
    }

    public void declineDM(String conversationId){
        var resp = given().spec(spec).when().post("/api/conversations/{id}/decline", conversationId);
        Http.assertOk(resp);
    }

    public Message post(String conversationId, MessageInput input){
        var resp = given().spec(spec).body(input).when().post("/api/conversations/{id}/messages", conversationId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<Message>>() {});
    }

    public ListConversationResponse list(){
        var resp = given().spec(spec).when().get("/api/conversations");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ListConversationResponse>>() {});
    }

    public ListMessagesResponse listMessages(String conversationId){
        var resp = given().spec(spec).when().get("/api/conversations/{id}/messages", conversationId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ListMessagesResponse>>() {});
    }

    public ConversationView get(String conversationId){
        var resp = given().spec(spec).get("/api/conversations/{id}", conversationId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ConversationView>>() {});
    }
}
