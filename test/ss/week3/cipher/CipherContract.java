package ss.week3.cipher;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks for the promises that ciphers make, for use in the test classes.
 */
public class CipherContract {
    /** Example texts for the checks. */
    private static final String[] TEXTS = {
        "", "Hello, World!", "xyz XYZ",
        "The quick brown fox jumps over the lazy dog"
    };

    /**
     * Checks the contract of Cipher: decrypting an encrypted text gives
     * back the original text.
     * @param cipher the cipher to check
     */
    public static void assertRoundTrip(Cipher cipher) {
        // TODO
    }

    /**
     * Checks that characters other than a to z and A to Z stay the same.
     * Only for ciphers that promise this, such as letter ciphers.
     * @param cipher the cipher to check
     */
    public static void assertKeepsNonLetters(Cipher cipher) {
        // TODO
    }
}
