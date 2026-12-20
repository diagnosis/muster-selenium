package app.safadev.muster.api;

import app.safadev.muster.api.clients.AuthApi;
import app.safadev.muster.data.Db;
import app.safadev.muster.data.Identities;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.cookie.CookieFilter;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class AuthFlowTest {
    private Db db;
    private AuthApi auth;

    @BeforeEach
    public void setup() {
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
    public void verifiedHikerCanLogIn() {
        var input = Identities.unique();
        var hiker = auth.signup(input);
        assertNull(hiker.verifiedAt());
        var tok = db.mintEmailVerification(hiker.id());
        var responseMessage = auth.verifyEmail(tok);
        assertEquals("Email is verified", responseMessage.message());
        hiker = auth.login(new Types.LoginInput(input.email(), input.password()));
        assertNotNull(hiker.verifiedAt());
        var me = auth.me();
        assertEquals(me.email(), input.email());
    }

}
