package app.safadev.muster.data;

import java.net.URI;
import java.sql.*;
import java.util.UUID;

public final class Db {
    private final String jdbcUrl;
    private final String user;
    private final String password;

    public Db(String databaseUrl) {
        URI uri = URI.create(databaseUrl);
        String[] userInfo = uri.getUserInfo().split(":", 2);
        this.user = userInfo[0];
        this.password = userInfo[1];
        this.jdbcUrl = "jdbc:postgresql://" + uri.getHost()
                + (uri.getPort() > 0 ? ":" + uri.getPort() : "")
                + uri.getPath()
                + (uri.getQuery() != null ? "?" + uri.getQuery() : "");
    }

    public int ping(){
        try (Connection conn = DriverManager.getConnection(jdbcUrl, user, password);
             PreparedStatement ps = conn.prepareStatement("select 1");
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }

    public String mintVerificationToken(String hikerId, String purpose, int ttlHours){
        var raw = Tokens.randomHex(32);
        String query = """
                INSERT INTO auth_tokens (id, hiker_id, token_hash, purpose, created_at, expires_at)
                VALUES (gen_random_uuid(), ?,?, ?, now(), now() + make_interval(hours => ?))
                """;

        try(Connection conn = DriverManager.getConnection(jdbcUrl, user, password);
            PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setObject(1, UUID.fromString(hikerId));
            ps.setString(2, Tokens.sha256Hex(raw));
            ps.setString(3, purpose);
            ps.setInt(4, ttlHours);
            ps.execute();

        }catch (SQLException  e){
            throw new IllegalStateException(e);
        }
        return raw;
    }

    public String mintEmailVerification(String hikerId){
        return mintVerificationToken(hikerId, "email_verification", 24);
    }
}
