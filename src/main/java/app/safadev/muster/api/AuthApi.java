package app.safadev.muster.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import app.safadev.muster.api.Types.*;

import static io.restassured.RestAssured.given;

public class AuthApi {
    private final RequestSpecification spec;
    public AuthApi(RequestSpecification spec) {
        this.spec =  spec;
    }

    public Hiker signup(RegisterInput input){
        var resp = given().spec(this.spec).body(input)
                .when().post("/api/auth/signup");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<Hiker>>(){});
    }


}
