package app.safadev.muster.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.util.Map;

public final class Types {

    private Types(){}

    public enum Experience{
        @JsonProperty("beginner") BEGINNER,
        @JsonProperty("intermediate") INTERMEDIATE,
        @JsonProperty("experienced") EXPERIENCED,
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

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Hiker(
            String id, String email,
            String name,
            Experience experience,
            String createdAt,
            String updatedAt,
            String verifiedAt){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ApiEnvelope<T>(T data, String correlationId, String timestamp){}

    @JsonIgnoreProperties(ignoreUnknown = true)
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

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ResponseMessage(String message){}

    public enum Difficulty{
        @JsonProperty("easy") EASY,
        @JsonProperty("moderate") MODERATE,
        @JsonProperty("hard") HARD,
    }

    public enum Pace{
        @JsonProperty("relaxed") RELAXED,
        @JsonProperty("moderate") MODERATE,
        @JsonProperty("fast") FAST,
    }

    public enum OutingStatus{
        @JsonProperty("open") OPEN,
        @JsonProperty("cancelled") CANCELLED
    }

    public enum Phase{
        @JsonProperty("upcoming") UPCOMING,
        @JsonProperty("in_progress") IN_PROGRESS,
        @JsonProperty("past") PAST,
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Outing(
      String id, String hostId, String title,
      String destination, String meetLabel, Double meetLat,
      Double meetLng, String startsAt, int maxSize,
      int hostSeats, Integer costPerSeatCents, Difficulty difficulty,
      Pace pace, String notes, OutingStatus status, String createdAt,
      String updatedAt, String conversationId, String endsAt,
      Phase phase, boolean isDiscussionOpen, Capacity capacity

    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Capacity(
        int peopleCount,
        int seatCapacity,
        int seatsShort,
        int spotsLeft,
        int waitingCount
    ){}

    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record CreateOutingInput(
            String title, String destination, String meetLabel,
            Double meetLat, Double meetLng,
            String startsAt, int maxSize,
            int hostSeats, Integer costPerSeatCents, Difficulty difficulty,
            Pace pace, String notes, String endsAt
    ){}
}
