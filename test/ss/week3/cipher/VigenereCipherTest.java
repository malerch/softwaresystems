package ss.week3.cipher;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ss.week3.cipher.CipherContract;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the vigenere cipher.
 */
public class VigenereCipherTest {
    Cipher cipher;

    @BeforeEach
    public void setUp() {
        this.cipher = new VigenereCipher("class");
    }

    @Test
    void encryptTest() {
        assertEquals("Rcexwt noehqdilaqy onwt tnzwtttsfep!",
                     cipher.encrypt("Prefer composition over inheritance!"));

        CipherContract.assertKeepsNonLetters(cipher);
    }

    @Test
    void decryptTest() {
        assertEquals("Prefer composition over inheritance!",
                     cipher.decrypt("Rcexwt noehqdilaqy onwt tnzwtttsfep!"));

        CipherContract.assertRoundTrip(cipher);
    }
}