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
        assertEquals("Kiltiznnrmt rh ufm", cipher.encrypt("Programming is fun"));
        CipherContract.assertKeepsNonLetters(cipher);
        assertEquals("", cipher.encrypt(""));

    }

    @Test
    void decryptTest() {
        assertEquals("Programming is fun", cipher.decrypt("Kiltiznnrmt rh ufm"));
        CipherContract.assertRoundTrip(cipher);
        assertEquals("", cipher.decrypt(""));
    }
}