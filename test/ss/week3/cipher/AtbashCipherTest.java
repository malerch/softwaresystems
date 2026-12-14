package ss.week3.cipher;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the atbash cipher.
 */
public class AtbashCipherTest {
    Cipher cipher;

    @BeforeEach
    public void setUp() {
        this.cipher = new AtbashCipher();
    }

    @Test
    void encryptTest() {
        assertEquals("Svool, Dliow!",
                     cipher.encrypt("Hello, World!"));
        assertEquals("cba CBA", cipher.encrypt("xyz XYZ"));

        assertEquals("123 !?, #", cipher.encrypt("123 !?, #"));

        // the letter e with an accent stays the same
        assertEquals("xzu\u00e9", cipher.encrypt("caf\u00e9"));
        assertEquals("", cipher.encrypt(""));

    }

    @Test
    void decryptTest() {
        assertEquals("Hello, World!",
                     cipher.decrypt("Svool, Dliow!"));
        assertEquals("xyz XYZ", cipher.decrypt("cba CBA"));
        assertEquals("Same", cipher.decrypt(cipher.encrypt("Same")));
        assertEquals("", cipher.decrypt(""));
        assertEquals("Programming is fun", cipher.decrypt("Kiltiznnrmt rh ufm"));

        assertEquals("Veni, vidi, vici", cipher.decrypt("Evmr, erwr, erxr"));
    }
}