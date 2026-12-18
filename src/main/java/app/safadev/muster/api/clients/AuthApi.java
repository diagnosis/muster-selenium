package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;
import app.safadev.muster.api.Types.*;

import java.util.Map;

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

    public Hiker login(LoginInput input){
        var resp = given().spec(this.spec).body(input)
                .when().post("/api/auth/login");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<Hiker>>(){});
    }

    public ResponseMessage verifyEmail(String token){
        var resp = given().spec(this.spec).body(Map.of("token", token))
                .when().post("/api/auth/verify-email");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<ResponseMessage>>() {});
    }

    public Hiker me(){
        var resp = given().spec(this.spec)
                .when().get("/api/auth/me");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<Hiker>>(){});
    }

    public Hiker updateProfile(UpdateProfileInput input){
        var resp = given().spec(this.spec).body(input)
                .when().patch("/api/me/profile");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<Hiker>>() {});
    }

}
