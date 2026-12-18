package app.safadev.muster.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.util.List;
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

    public enum HikerRole{
        @JsonProperty("rider") RIDER,
        @JsonProperty("driver") DRIVER,
    }

    public enum RequestStatus {
        @JsonProperty("requested") REQUESTED,
        @JsonProperty("accepted") ACCEPTED,
        @JsonProperty("declined") DECLINED,
        @JsonProperty("withdrawn") WITHDRAWN,
        @JsonProperty("removed") REMOVED,
    }
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record JoinRequestInput(
        HikerRole role,
        Integer seatsOffered,
        Integer guests,
        String note
    ){
        public static JoinRequestInput rider(Integer guest, String note){
            return new JoinRequestInput(HikerRole.RIDER, 0, guest, note);
        }
        public static JoinRequestInput rider(){
            return rider(0, null);
        }
        public static JoinRequestInput driver(int seatsOffered, int guests) {
            return driver(seatsOffered, guests, null);
        }

        public static JoinRequestInput driver(int seatsOffered, int guests, String note) {
            return new JoinRequestInput(HikerRole.DRIVER, seatsOffered, guests, note);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record JoinRequest(
            String id,
            String outingId,
            String hikerId,
            RequestStatus status,
            HikerRole role,
            Integer seatsOffered,
            Integer guests,
            String note
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Member(
            String requestId,
            String hikerId,
            String name,
            Experience experience
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record OutingDetail(
            Outing outing,
            Member host,
            List<Member> roster,
            JoinRequest myRequest,
            List<ListedHiker> waiting,
            List<ListedHiker> withdrawn,
            int peopleCount,
            int seatCapacity,
            int seatsShort,
            int spotsLeft,
            int waitingCount
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ListedHiker(
            String hikerId,
            String name,
            HikerRole role,
            Integer seatsOffered,
            Integer guests,
            boolean isMe
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record OutingComment(
            String id,
            String outingId,
            String hikerId,
            String parentId,
            String body,
            String createdAt
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record CommentView(
            String id,
            String outingId,
            String hikerId,
            String parentId,
            String body,
            String createdAt,
            boolean deleted,
            String authorName,
            int likeCount,
            boolean likedByMe
    ){}


    public record ListCommentResponse(
           List<CommentView> comments
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record CommentInput(
            String body,
            String parentId
    ){}

    public enum ConversationKind {
        @JsonProperty("outing") OUTING,
        @JsonProperty("dm") DM,
    }

    public enum DMStatus{
        @JsonProperty("pending") PENDING,
        @JsonProperty("accepted") ACCEPTED,
        @JsonProperty("declined") DECLINED,
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ConversationResponse(
            String id,
            ConversationKind kind,
            String outingId,
            String dmA,
            String dmB,
            String dmInitiator,
            DMStatus dmStatus,
            String dmDeclinedBy,
            String createdAt
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Participant(
            String hikerId,
            String name
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ConversationView(
            String id,
            ConversationKind kind,
            String outingTitle,
            String outingStartsAt,
            List<Participant> participants,
            String outingId,
            String outingHostId,
            String dmA,
            String dmB,
            String dmInitiator,
            DMStatus dmStatus,
            String dmDeclinedBy,
            String createdAt,
            Boolean isDiscussionOpen
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record Message(
            String id,
            String conversationId,
            String hikerId,
            int seq,
            String body,
            String createdAt
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ListMessagesResponse(
            List<Message> messages
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ListConversationResponse(
            List<ConversationSummary> conversations
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record ConversationSummary(
            String id,
            ConversationKind kind,
            String title,
            DMStatus dmStatus,
            String dmInitiator
    ){}

    public record MessageInput(String body){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record NotificationEvent(
            String id,
            String hikerId,
            String kind,
            Map<String, Object> payload,
            String createdAt,
            String readAt
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record NotificationsResponse(
            List<NotificationEvent> notifications,
            int unreadCount
    ){}
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ListNotificationsParams(Integer limit, Integer offset){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record UpdateProfileInput(
            String name,
            Experience experience,
            String homeArea,
            String bio,
            String gender
    ){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public record HikerCard(
            String id,
            String name,
            Experience experience,
            String homeArea,
            String bio,
            int hostedCount,
            int wentCount,
            String memberSince,
            boolean canDm
    ){}

}
