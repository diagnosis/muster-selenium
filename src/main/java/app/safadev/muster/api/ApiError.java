package app.safadev.muster.api;
import app.safadev.muster.api.Types.*;

public class ApiError extends RuntimeException{
    private final int httpStatus;
    private final ApiErrorDetails apiErrorDetails;
    private final String raw;


    public ApiError(int httpStatus, ApiErrorDetails details, String raw) {
        super(buildMessage(httpStatus, details, raw));
        this.httpStatus = httpStatus;
        this.apiErrorDetails = details;
        this.raw = raw;
    }

    private static String buildMessage(int httpStatus, ApiErrorDetails apiErrorDetails, String raw){
        if (apiErrorDetails == null){
            return String.format("httpStatus:%d, message:%s", httpStatus, raw);
        }
        return String.format("httpStatus:%d, code:%s, message:%s, correlation_id:%s, timestamp:%s",
                httpStatus, apiErrorDetails.code(), apiErrorDetails.message(), apiErrorDetails.correlationId(), apiErrorDetails.timestamp());
    }

    public int httpStatus(){
        return this.httpStatus;
    }
    public ApiErrorDetails apiErrorDetails(){
        return this.apiErrorDetails;
    }
    public String raw(){
        return this.raw;
    }


}
