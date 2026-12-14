package ss.week3.cipher;

import static java.lang.Character.toLowerCase;

/**
 * Class for a vigenere cipher implementing the cipher interface directly.
 */
public class VigenereCipher implements Cipher {
    private String key;

    public VigenereCipher(String key) {
        this.key = key;
    }

    /**
     * Decrypts a message in the cipher.
     * @param args commandline args (unused
     */
    public static void main(String[] args) {
        VigenereCipher cipher = new VigenereCipher("class");
        System.out.println(cipher.decrypt("Rcexwt noehqdilaqy onwt tnzwtttsfep!"));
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
     * Encrypts a plaintext in the cipher.
     * @param text readable text to encrypt
     * @return encrypted ciphertext
     */
    @Override
    public String encrypt(String text) {
        char[] plaintext = text.toCharArray();
        char[] ciphertext = new char[plaintext.length];
        int keyIdx = 0;
        for (int i = 0; i < plaintext.length; i++) {
            int shift = 0;
            if (toLowerCase(plaintext[i]) >= 'a' && toLowerCase(plaintext[i]) <= 'z') {
                shift = (int) (key.charAt(keyIdx % key.length()) - 'a');
                keyIdx++;
            }
            ciphertext[i] = shiftLetter(plaintext[i], shift);
        }
        return new String(ciphertext);
    }

    /**
     * Decrypts a ciphertext in the cipher.
     * @param text unreadable text to decrypt
     * @return decrypted plaintext
     */
    @Override
    public String decrypt(String text) {
        char[] inverseKey = new char[key.length()];

        for (int i = 0; i < inverseKey.length; i++) {
            inverseKey[i] = (char) ('a' + (26 - (key.charAt(i) - 'a')));
        }

        key = new String(inverseKey);
        return encrypt(text);
    }
}