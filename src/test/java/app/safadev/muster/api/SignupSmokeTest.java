package app.safadev.muster.api;

import app.safadev.muster.data.Identities;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;

public class SignupSmokeTest {

    @Test
    public void signupReturnsSomething(){
        var input = Identities.unique();

        given().baseUri("http://localhost:8088")
                .contentType(ContentType.JSON)
                .body(input)
                .when()
                .post("/api/auth/signup")
                .then()
                .log().all();

    }

}
