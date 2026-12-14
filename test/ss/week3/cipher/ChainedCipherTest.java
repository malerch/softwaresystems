package ss.week3.cipher;

import com.sun.net.httpserver.Filter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the chained cipher.
 */
public class ChainedCipherTest {
    Cipher cipher;

    @BeforeEach
    public void setUp() {
        this.cipher = new ChainedCipher(
                new Cipher[] {
                        new CaesarCipher(3),
                        new AtbashCipher(),
                        new Rot13Cipher(),
                        new VigenereCipher("class"),
                }
        );
    }

    @Test
    void encryptTest() {
        assertEquals("Eqyqn, Pgsqy!",
                     cipher.encrypt("Hello, World!"));

        CipherContract.assertKeepsNonLetters(cipher);
    }

    @Test
    void decryptTest() {
        assertEquals("Hello, World!",
                     cipher.decrypt("Eqyqn, Pgsqy!"));

        CipherContract.assertRoundTrip(cipher);
    }

    @Test
    void testWrongOrder() {
        cipher = new ChainedCipher(
                new Cipher[] {
                        new VigenereCipher("class"),
                        new Rot13Cipher(),
                        new AtbashCipher(),
                        new CaesarCipher(3)
                }
        );
        assertNotEquals("Hello, World!", cipher.decrypt("Eqyqn, Pgsqy!"));
    }
}