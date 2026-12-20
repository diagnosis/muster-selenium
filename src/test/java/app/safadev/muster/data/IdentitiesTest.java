package app.safadev.muster.data;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class IdentitiesTest {

    @Test
    public void validateUnique() {
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 500; i++) {
            var hiker = Identities.unique();
            seen.add(hiker.email());
            assertTrue(hiker.email().endsWith("@" + Identities.HOST));
        }
        assertEquals(500, seen.size());

    }

}