package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import app.safadev.muster.api.Types;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class HikerApi {
    private final RequestSpecification spec;
    public HikerApi(RequestSpecification spec) {
        this.spec =  spec;
    }
    public Types.HikerCard card(String hikerId){
        var resp = given().spec(spec).when().get("/api/hikers/{id}", hikerId);
        return Http.unwrap(resp, new TypeRef<Types.ApiEnvelope<Types.HikerCard>>() {});
    }
}
