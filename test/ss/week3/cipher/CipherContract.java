package ss.week3.cipher;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks for the promises that ciphers make, for use in the test classes.
 */
public class CipherContract {
    /** Example texts for the checks. */
    private static final String[] TEXTS = {
        "", "Hello, World!", "xyz XYZ",
        "The quick brown fox jumps over the lazy dog", "[] {}"
    };

    /**
     * Checks the contract of Cipher: decrypting an encrypted text gives
     * back the original text.
     * @param cipher the cipher to check
     */
    public static void assertRoundTrip(Cipher cipher) {
        for (String TEXT : TEXTS) {
            assertEquals(cipher.decrypt(cipher.encrypt(TEXT)), TEXT);
        }
    }

    /**
     * Checks that characters other than a to z and A to Z stay the same.
     * Only for ciphers that promise this, such as letter ciphers.
     * @param cipher the cipher to check
     */
    public static void assertKeepsNonLetters(Cipher cipher) {
        for (String TEXT : TEXTS) {
            char[] textArr = TEXT.toCharArray();
            char[] ciphertext = cipher.encrypt(TEXT).toCharArray();
            for (int i = 0; i < textArr.length; i++) {
                char c = Character.toLowerCase(textArr[i]);
                if (c < 'a' || c > 'z') {
                    assertEquals(ciphertext[i], c);
                }
            }
        }
    }
}
