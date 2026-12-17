package app.safadev.muster.core;

import io.github.cdimascio.dotenv.Dotenv;

import java.util.Objects;

public final class Config {
    private static final Dotenv ENV = Dotenv.configure().ignoreIfMissing().load();

    private Config(){}

    public static String apiUrl(){
        return ENV.get("API_URL", "http://localhost:8088");
    }

    public static String dbURL(){
      if(ENV.get("DATABASE_URL").isEmpty()){
          throw new IllegalStateException("DATABASE_URL is not set");
      }
      return ENV.get("DATABASE_URL");
    }
}
