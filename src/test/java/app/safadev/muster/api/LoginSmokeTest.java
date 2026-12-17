package app.safadev.muster.api;

import app.safadev.muster.data.Identities;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginSmokeTest extends BaseApiTest {

    @Test
    public void freshLoginExpectError(){

        var hiker = createActor(false);
        var email = hiker.hiker().email();
        var password = hiker.password();
        var loginInput = new Types.LoginInput(email,password);
        var err = Assert.expectThrows(ApiError.class, ()->hiker.auth().login(loginInput));
        Assert.assertEquals(err.httpStatus(), 403);
        Assert.assertEquals(err.apiErrorDetails().message(), "email needs to be verified.");
    }

}
