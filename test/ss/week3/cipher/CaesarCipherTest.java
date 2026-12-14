package ss.week3.cipher;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the caesar cipher.
 */
public class CaesarCipherTest {
    Cipher cipher;

    @BeforeEach
    public void setUp() {
        this.cipher = new CaesarCipher(3);
    }

    @Test
    void encryptTest() {
        assertEquals("abc ABC", cipher.encrypt("xyz XYZ"));
        CipherContract.assertKeepsNonLetters(cipher);
        assertEquals("", cipher.encrypt(""));

        cipher = new CaesarCipher(10);
        assertEquals("Foxs, fsns, fsms", cipher.encrypt("Veni, vidi, vici"));

        cipher = new CaesarCipher(36);
        assertEquals("Foxs, fsns, fsms", cipher.encrypt("Veni, vidi, vici"));
    }

    @Test
    void decryptTest() {
        assertEquals("xyz XYZ", cipher.decrypt("abc ABC"));
        CipherContract.assertRoundTrip(cipher);

        cipher = new CaesarCipher(10);
        assertEquals("Veni, vidi, vici", cipher.decrypt("Foxs, fsns, fsms"));

        cipher = new CaesarCipher(36);
        assertEquals("Veni, vidi, vici", cipher.decrypt("Foxs, fsns, fsms"));

        assertEquals("", cipher.decrypt(""));
    }
}