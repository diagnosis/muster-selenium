package app.safadev.muster.api;

import app.safadev.muster.core.Config;
import app.safadev.muster.data.Db;
import app.safadev.muster.data.Identities;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.cookie.CookieFilter;
import app.safadev.muster.api.Types.*;
import io.restassured.http.ContentType;

public record Actor(Hiker hiker, String password, AuthApi auth, OutingApi outings ,CookieFilter cookies) {
    public static Actor create(Db db, boolean verified) {
        var cookies = new CookieFilter();
        var spec = new RequestSpecBuilder()
                .setBaseUri(Config.apiUrl())
                .setContentType(ContentType.JSON)
                .addFilter(cookies)
                .build();
        var auth = new AuthApi(spec);

        var input = Identities.unique();
        var hiker = auth.signup(input);
        var outing = new OutingApi(spec);
        if (!verified){
            return new Actor(hiker, input.password(), auth, outing, cookies);
        }

        var raw = db.mintEmailVerification(hiker.id());
        auth.verifyEmail(raw);
        hiker = auth.login(new LoginInput(input.email(), input.password()));
        return new Actor(hiker, input.password(), auth, outing, cookies);
    }


    public static Actor create(Db db) {
        return create(db, true);
    }
}
