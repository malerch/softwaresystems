package ss.week3.cipher;

/**
 * Class for a Caesar cipher implementing the cipher interface.
 */
public class CaesarCipher implements Cipher {
    private int shift;

    /**
     * Shifts greater than 26 are accepted, and will wrap.
     * @param shift shift for the cipher
     */
    public CaesarCipher(int shift) {
        this.shift = shift % 26;
    }


    public static void main(String[] args) {
            CaesarCipher cipher = new CaesarCipher(3);
        cipher.encrypt("Hello, World!");
        cipher.encrypt("xyz XYZ");
        cipher.encrypt("caf\u00e9");
        System.out.println(new CaesarCipher(62).decrypt("Foxs, fsns, fsms"));
    }

    /**
     * Shifts a letter the given number of places further in the alphabet,
     * wrapping around from z to a. The letter keeps its case.
     * @param c the character to shift
     * @param shift the number of places, from 0 to 25
     * @return the shifted letter, or c itself if it is not one of the
     *         letters a to z or A to Z
     */
    public static char shiftLetter(char c, int shift) {
        if (c >= 'a' && c <= 'z') {
            return (char) ((c - 'a' + shift) % 26 + 'a');
        } else if (c >= 'A' && c <= 'Z') {
            return (char) ((c - 'A' + shift) % 26 + 'A');
        }
        return c;
    }

    /**
     * Encrypts a text with the Caesar cipher: every letter is shifted the
     * given number of places.
     * @param text the text to encrypt
     * @return the encrypted text
     */
    @Override
    public String encrypt(String text) {
        char[] plaintext = text.toCharArray();
        char[] ciphertext = new char[plaintext.length];
        for (int i = 0; i < plaintext.length; i++) {
            ciphertext[i] = shiftLetter(plaintext[i], shift);
        }
        return new String(ciphertext);
    }

    /**
     * Decrypts a text that was encrypted with caesarEncrypt.
     * @param text the text to decrypt
     * @return the decrypted text
     */
    @Override
    public String decrypt(String text) {
        shift = 26 - shift;
        String plaintext = encrypt(text);
        shift = -shift + 26;
        return plaintext;
    }
}