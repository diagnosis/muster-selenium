package app.safadev.muster.api;

import app.safadev.muster.api.clients.AuthApi;
import app.safadev.muster.data.Identities;
import io.restassured.builder.RequestSpecBuilder;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import app.safadev.muster.api.Types.*;



public class SignupSmokeTest {
    private AuthApi auth;

    @BeforeClass
    public void setUp(){
        var spec = new RequestSpecBuilder()
                .setBaseUri("http://localhost:8088")
                .setContentType(ContentType.JSON)
                .build();
        auth = new AuthApi(spec);
    }

    @Test
    public void signupReturnsSomething(){
        var input = Identities.unique();

        Hiker hiker = auth.signup(input);
        Assert.assertEquals(hiker.email(), input.email());
        Assert.assertEquals(hiker.name(), input.name());
        Assert.assertNotNull(hiker.id());
        Assert.assertNull(hiker.verifiedAt());
    }

    @Test
    public void signupReturnsError(){
        var input = Identities.unique().withPassword("short");
        var err = Assert.expectThrows(ApiError.class, ()->auth.signup(input));
        Assert.assertEquals(err.httpStatus(), 400);
        Assert.assertEquals(err.apiErrorDetails().message(), "validation failed");
        Assert.assertEquals(err.apiErrorDetails().details().get("password"), "Password must be at least 8 characters");
    }

}
