package app.safadev.muster.data;

import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class DbTest {

    @Test
    public void pingReturnsOne() {
        String url = Dotenv.configure().ignoreIfMissing().load().get("DATABASE_URL");
        var db = new Db(url);
        assertEquals(1, db.ping());
    }

}