package ss.week1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests the Caesar cipher of SecretMessages.
 */
public class CaesarTest {
    @Test
    void shiftLetterTest() {
        assertEquals('d', CaesarCipher.shiftLetter('a', 3));
        assertEquals('D', CaesarCipher.shiftLetter('A', 3));
        assertEquals('b', CaesarCipher.shiftLetter('y', 3));
        assertEquals('!', CaesarCipher.shiftLetter('!', 3));
    }

    @Test
    void encryptTest() {
        assertEquals("Khoor, Zruog!",
                     CaesarCipher.caesarEncrypt("Hello, World!", 3));
        assertEquals("abc ABC", CaesarCipher.caesarEncrypt("xyz XYZ", 3));
        assertEquals("123 !?, #", CaesarCipher.caesarEncrypt("123 !?, #", 5));
        // the letter e with an accent stays the same
        assertEquals("fdi\u00e9", CaesarCipher.caesarEncrypt("caf\u00e9", 3));
        assertEquals("", CaesarCipher.caesarEncrypt("", 3));
    }

    @Test
    void decryptTest() {
        assertEquals("Hello, World!",
                     CaesarCipher.caesarDecrypt("Khoor, Zruog!", 3));
        assertEquals("xyz XYZ", CaesarCipher.caesarDecrypt("abc ABC", 3));
        assertEquals("Same", CaesarCipher.caesarDecrypt("Same", 0));
    }
}
