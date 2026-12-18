package app.safadev.muster.api.clients;

import app.safadev.muster.api.Http;
import app.safadev.muster.api.Types.*;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class NotificationApi {
    private final RequestSpecification spec;
    public NotificationApi(RequestSpecification spec){
        this.spec = spec;
    }
    public NotificationsResponse list(ListNotificationsParams params){
        var resp = given().spec(spec)
                .queryParam("limit", params.limit())
                .queryParam("offset", params.offset())
                .when().get("/api/notifications");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<NotificationsResponse>>() {});
    }
    public NotificationsResponse list() {
        var resp = given().spec(spec).when().get("/api/notifications");
        return Http.unwrap(resp, new TypeRef<ApiEnvelope<NotificationsResponse>>() {});
    }
}
