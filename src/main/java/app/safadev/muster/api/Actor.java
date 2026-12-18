package app.safadev.muster.api;

import app.safadev.muster.api.clients.*;
import app.safadev.muster.core.Config;
import app.safadev.muster.data.Db;
import app.safadev.muster.data.Identities;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.cookie.CookieFilter;
import app.safadev.muster.api.Types.*;
import io.restassured.http.ContentType;

public record Actor(
        Hiker hiker,
        String password,
        AuthApi auth,
        OutingApi outings,
        JoinRequestApi joinRequests,
        CommentApi comments,
        ConversationApi conversations,
        NotificationApi notifications,
        HikerApi hikers,
        CookieFilter cookies) {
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
        var joinRequests = new JoinRequestApi(spec);
        var comments = new CommentApi(spec);
        var conversations = new ConversationApi(spec);
        var notif = new NotificationApi(spec);
        var hikers = new HikerApi(spec);
        if (!verified){
            return new Actor(hiker, input.password(), auth, outing, joinRequests, comments, conversations, notif, hikers, cookies);
        }

        var raw = db.mintEmailVerification(hiker.id());
        auth.verifyEmail(raw);
        hiker = auth.login(new LoginInput(input.email(), input.password()));
        return new Actor(hiker, input.password(), auth, outing, joinRequests, comments, conversations, notif, hikers, cookies);
    }


    public static Actor create(Db db) {
        return create(db, true);
    }
}
