package app.safadev.muster.api;

public final class Types {

    private Types(){}

    public enum Experience{BEGINNER, INTERMEDIATE, EXPERIENCED}

    public record RegisterInput(
            String name, String email,
            String password,
            Experience experience){}

}
