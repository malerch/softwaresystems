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
        assertEquals("Khoor, Zruog!",
                     cipher.encrypt("Hello, World!"));
        assertEquals("abc ABC", cipher.encrypt("xyz XYZ"));

        cipher = new CaesarCipher(5);
        assertEquals("123 !?, #", cipher.encrypt("123 !?, #"));

        cipher = new CaesarCipher(3);
        // the letter e with an accent stays the same
        assertEquals("fdi\u00e9", cipher.encrypt("caf\u00e9"));
        assertEquals("", cipher.encrypt(""));

        cipher = new CaesarCipher(42);
        assertEquals("Foxs, fsns, fsms", cipher.decrypt("Veni, vidi, vici"));
    }

    @Test
    void decryptTest() {
        assertEquals("Hello, World!",
                     cipher.decrypt("Khoor, Zruog!"));
        assertEquals("xyz XYZ", cipher.decrypt("abc ABC"));
        assertEquals("Same", cipher.decrypt(cipher.encrypt("Same")));
        assertEquals("", cipher.decrypt(""));
        assertEquals("Programming is fun", cipher.decrypt("Surjudpplqj lv ixq"));

        cipher = new CaesarCipher(0);
        assertEquals("Same", cipher.decrypt("Same"));

        cipher = new CaesarCipher(10);
        assertEquals("Veni, vidi, vici", cipher.decrypt("Foxs, fsns, fsms"));

        cipher = new CaesarCipher(36);
        assertEquals("Veni, vidi, vici", cipher.decrypt("Foxs, fsns, fsms"));
    }
}