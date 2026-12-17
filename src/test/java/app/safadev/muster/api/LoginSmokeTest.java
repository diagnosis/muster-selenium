package app.safadev.muster.api;

import app.safadev.muster.data.Identities;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginSmokeTest {
    private AuthApi auth;
    @BeforeClass
    public void setup(){
        var spec = new RequestSpecBuilder()
                .setBaseUri("http://localhost:8088")
                .setContentType(ContentType.JSON)
                .build();
        auth = new AuthApi(spec);
    }
    @Test
    public void freshLoginExpectError(){
        var input = Identities.unique();
        var hiker = auth.signup(input);
        var loginInput = new Types.LoginInput(input.email(),input.password());
        var err = Assert.expectThrows(ApiError.class, ()->auth.login(loginInput));
        Assert.assertEquals(err.httpStatus(), 403);
        Assert.assertEquals(err.apiErrorDetails().message(), "email needs to be verified.");
    }

}
