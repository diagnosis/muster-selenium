package app.safadev.muster.api;

import app.safadev.muster.api.Types.Hiker;
import app.safadev.muster.api.clients.AuthApi;
import app.safadev.muster.data.Identities;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class SignupSmokeTest {
    private AuthApi auth;

    @BeforeEach
    public void setUp() {
        var spec = new RequestSpecBuilder()
                .setBaseUri("http://localhost:8088")
                .setContentType(ContentType.JSON)
                .build();
        auth = new AuthApi(spec);
    }

    @Test
    public void signupReturnsSomething() {
        var input = Identities.unique();

        Hiker hiker = auth.signup(input);
        assertEquals(hiker.email(), input.email());
        assertEquals(hiker.name(), input.name());
        assertNotNull(hiker.id());
        assertNull(hiker.verifiedAt());
    }

    @Test
    public void signupReturnsError() {
        var input = Identities.unique().withPassword("short");
        var err = assertThrows(ApiError.class, () -> auth.signup(input));
        assertEquals(400, err.httpStatus());
        assertEquals("validation failed", err.apiErrorDetails().message());
        assertEquals("Password must be at least 8 characters", err.apiErrorDetails().details().get("password"));
    }

}
