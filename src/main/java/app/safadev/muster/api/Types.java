package app.safadev.muster.api;

import com.fasterxml.jackson.annotation.JsonValue;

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

    public record RegisterInput(
            String name, String email,
            String password,
            Experience experience){}

}
