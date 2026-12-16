package app.safadev.muster.api;


import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import app.safadev.muster.api.Types.*;

public final class Http {
    private Http(){
    }

    public static <T> T unwrap(Response resp, TypeRef<ApiEnvelope<T>> type){
        if(!(resp.statusCode() == 200 || resp.statusCode() == 201)){
           throw toApiError(resp);
        }
        var body = resp.as(type);
        return body.data();
    }

    public static void assertOk(Response resp){
        if (resp.statusCode() >199 && resp.statusCode() < 300) return;
        throw toApiError(resp);
    }

    private static ApiError toApiError(Response resp){
        var text = resp.asString();
        ApiErrorDetails detail = null;

        try {
            detail = resp.as(ApiErrorBody.class).error();
        }catch (Exception e){
            System.out.println("could not parse error body: " + e);
        }

        return new ApiError(resp.statusCode(), detail, text);
    }
}
