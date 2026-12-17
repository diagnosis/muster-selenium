package app.safadev.muster.api;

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

}
