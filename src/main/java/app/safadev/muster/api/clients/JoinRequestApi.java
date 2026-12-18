package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import app.safadev.muster.api.Types.*;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class JoinRequestApi {
    private final RequestSpecification spec;
    public JoinRequestApi(RequestSpecification spec){
        this.spec = spec;
    }

    public JoinRequest create(String outingId, JoinRequestInput input){
        var resp = given().spec(spec).body(input)
                .when().post("/api/outings/{id}/requests", outingId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<JoinRequest>>(){});
    }
    public JoinRequest create(String outingId){
        var input = JoinRequestInput.rider();
        return create(outingId, input);
    }

    public ResponseMessage accept(String joinRequestId){
        var resp = given().spec(spec).when().post("/api/requests/{id}/accept", joinRequestId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }

    public ResponseMessage decline(String joinRequestId){
        var resp = given().spec(spec).when().post("/api/requests/{id}/decline", joinRequestId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }
}
