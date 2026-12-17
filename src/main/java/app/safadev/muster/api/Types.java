package app.safadev.muster.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.util.Map;

public final class Types {

    private Types(){}

    public enum Experience{
        BEGINNER("beginner"),
        INTERMEDIATE("intermediate"),
        EXPERIENCED("experienced");

        private final String value;
        Experience(String value){
            this.value = value;
        }

        @JsonValue
        public String value(){
            return value;
        }
    }

    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record RegisterInput(
            String name, String email,
            String password,
            Experience experience,
            String homeArea,
            String bio,
            String gender
    ){

        public RegisterInput withPassword(String password) {
            return new RegisterInput(name, email, password, experience, homeArea, bio, gender);
        }
    }

    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Hiker(
            String id, String email,
            String name,
            Experience experience,
            String createdAt,
            String updatedAt,
            String verifiedAt){}

    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ApiEnvelope<T>(T data, String correlationId, String timestamp){}

    public record ApiErrorBody(ApiErrorDetails error){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ApiErrorDetails(
            Integer status,
            String code,
            String message,
            Map<String, String> details,
            String correlationId,
            String timestamp
    ){
    }

    public record LoginInput(String email, String password){}

    public record ResponseMessage(String message){}

}
