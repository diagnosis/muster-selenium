package app.safadev.muster.data;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

public final class Tokens {
    private Tokens(){
    }

    public static String randomHex(int b){
        byte[] buff = new byte[b];
        new SecureRandom().nextBytes(buff);
        return HexFormat.of().formatHex(buff);
    }

    public static String sha256Hex(String raw){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        }catch (NoSuchAlgorithmException e){
            throw new IllegalStateException(e);
        }
    }

}
