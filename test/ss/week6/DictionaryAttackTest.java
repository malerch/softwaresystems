package ss.week6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ss.week6.dictionaryattack.DictionaryAttack;

/**
 * Tests the dictionary attack on the leaked password file.
 * @author Jip Spel
 */
public class DictionaryAttackTest {
    /** The folder with the password file. */
    private static final String PATH = "test/ss/week6/";

    /** The attack on the leaked password file. */
    private DictionaryAttack attack;

    @BeforeEach
    public void setUp() throws IOException {
        attack = new DictionaryAttack(PATH + "LeakedPasswords.txt");
    }

    /** Tests the hash of a known password. */
    @Test
    public void testHash() {
        assertEquals("5f4dcc3b5aa765d61d8327deb882cf99",
                     DictionaryAttack.hash("password"));
    }

    /** Tests cracking with a short word list. */
    @Test
    public void testCrack() {
        Map<String, String> found = attack.crack(
                List.of("spongebob", "donkey", "notapassword"));
        assertEquals(Map.of("katrine", "spongebob", "torben", "donkey"),
                     found);
    }
}
