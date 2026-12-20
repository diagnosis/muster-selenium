package app.safadev.muster.api;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LoginSmokeTest extends BaseApiTest {

    @Test
    public void freshLoginExpectError() {

        var hiker = createActor(false);
        var email = hiker.hiker().email();
        var password = hiker.password();
        var loginInput = new Types.LoginInput(email, password);
        var err = assertThrows(ApiError.class, () -> hiker.auth().login(loginInput));
        assertEquals(403, err.httpStatus());
        assertEquals("email needs to be verified.", err.apiErrorDetails().message());
    }

}
