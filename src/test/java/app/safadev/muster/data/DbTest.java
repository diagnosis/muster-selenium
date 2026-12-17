package app.safadev.muster.data;

import io.github.cdimascio.dotenv.Dotenv;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class DbTest {

    @Test
    public void pingReturnsOne(){
        String url = Dotenv.configure().ignoreIfMissing().load().get("DATABASE_URL");
        var db = new Db(url);
        assertEquals(db.ping(), 1);
    }

}