package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import app.safadev.muster.data.OutingBuilder;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;
import app.safadev.muster.api.Types.*;

import static io.restassured.RestAssured.given;

public class OutingApi {

    private final RequestSpecification spec;

    public OutingApi(RequestSpecification spec){
        this.spec = spec;
    }

    public Outing create(CreateOutingInput input){
        var resp = given().spec(spec).body(input).when().post("/api/outings");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<Outing>>(){});
    }

    public Outing create(){
        var input = new OutingBuilder().build();
        return create(input);
    }

    public ResponseMessage cancel(String outingId){
        var resp = given().spec(spec).when().post("/api/outings/{id}/cancel", outingId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }

    public OutingDetail detail(String outingId){
        var resp = given().spec(spec).when().get("/api/outings/{id}", outingId);
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<OutingDetail>>() {});
    }

}
