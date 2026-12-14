package ss.week1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests the Vigenere cipher of SecretMessages.
 */
public class VigenereTest {
    @Test
    void encryptTest() {
        assertEquals("Lxfopv ef rnhr!",
                     CaesarCipher.vigenereEncrypt("Attack at dawn!", "lemon"));
    }

    @Test
    void keyRepeatsTest() {
        // Without the spaces, the letters are encrypted in the same way:
        // spaces do not use up a letter of the key.
        assertEquals("LXFOPVEFRNHR",
                     CaesarCipher.vigenereEncrypt("ATTACKATDAWN", "lemon"));
        assertEquals("bcd", CaesarCipher.vigenereEncrypt("abc", "b"));
    }

    @Test
    void decryptTest() {
        assertEquals("Attack at dawn!",
                     CaesarCipher.vigenereDecrypt("Lxfopv ef rnhr!", "lemon"));
        assertEquals("xyz", CaesarCipher.vigenereDecrypt("abc", "d"));
    }

    @Test
    void nonalphaTest() {
        assertEquals("béc",
                     CaesarCipher.vigenereEncrypt("aéa", "bc"));
    }
}
