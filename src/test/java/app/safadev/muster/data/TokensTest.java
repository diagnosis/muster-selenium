package app.safadev.muster.data;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class TokensTest {

    @Test
    public void randomHexLen64() {
        var hex = Tokens.randomHex(32);
        assertEquals(64, hex.length());
    }

    @Test
    public void twoRandomCallsNotEqual() {
        assertNotEquals(Tokens.randomHex(32), Tokens.randomHex(32));
    }

    @Test
    public void sha256ReturnsSameHex() {
        var s = "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad";
        assertEquals(s, Tokens.sha256Hex("abc"));
    }

}