package ss.week3.cipher;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ss.week3.cipher.CipherContract;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the rot13 cipher.
 */
public class Rot13CipherTest {
    Cipher cipher;

    @BeforeEach
    public void setUp() {
        this.cipher = new Rot13Cipher();
    }

    @Test
    void encryptTest() {
        assertEquals("Uryyb, Jbeyq!",
                     cipher.encrypt("Hello, World!"));

        CipherContract.assertKeepsNonLetters(cipher);
    }

    @Test
    void decryptTest() {
        assertEquals("Hello, World!",
                     cipher.decrypt("Uryyb, Jbeyq!"));

        CipherContract.assertRoundTrip(cipher);
    }
}