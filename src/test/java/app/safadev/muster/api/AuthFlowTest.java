package app.safadev.muster.api;

import app.safadev.muster.data.Db;
import app.safadev.muster.data.Identities;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.cookie.CookieFilter;
import io.restassured.http.ContentType;
import org.checkerframework.checker.units.qual.A;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AuthFlowTest {
    private Db db;
    private AuthApi auth;

    @BeforeClass
    public void setup(){
        String dbUrl = Dotenv.configure().ignoreIfMissing().load().get("DATABASE_URL");
        var spec = new RequestSpecBuilder()
                .setBaseUri("http://localhost:8088")
                .setContentType(ContentType.JSON)
                .addFilter(new CookieFilter())
                .build();
        db = new Db(dbUrl);
        auth = new AuthApi(spec);
    }

    @Test
    public void verifiedHikerCanLogIn(){
        var input = Identities.unique();
        var hiker = auth.signup(input);
        Assert.assertNull(hiker.verifiedAt());
        var tok = db.mintEmailVerification(hiker.id());
        var responseMessage = auth.verifyEmail(tok);
        Assert.assertEquals(responseMessage.message(), "Email is verified");
        hiker = auth.login(new Types.LoginInput(input.email(), input.password()));
        Assert.assertNotNull(hiker.verifiedAt());
        var me = auth.me();
        Assert.assertEquals(me.email(), input.email());
    }

}
