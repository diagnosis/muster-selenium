package app.safadev.muster.api;

import app.safadev.muster.core.Config;
import app.safadev.muster.data.Db;

public abstract class BaseApiTest {

    protected static final Db DB  = new Db(Config.dbURL());

    protected Actor createActor(){
        return Actor.create(DB);
    }

    protected Actor createActor(boolean verified){
        return Actor.create(DB, verified);
    }
}
