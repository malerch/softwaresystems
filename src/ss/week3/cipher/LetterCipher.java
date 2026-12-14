package ss.week3.cipher;

import java.util.function.Function;

public abstract class LetterCipher implements Cipher {
    /**
     * Returns the replacement of a single letter when encrypting.
     * Letters are given as their position in the alphabet:
     * 0 for a, 1 for b, ..., 25 for z.
     * @param letter the position of the letter, between 0 and 25
     * @return the position of the replacement letter, between 0 and 25
     */
    protected abstract int encryptLetter(int letter);

    /**
     * Returns the replacement of a single letter when decrypting, undoing
     * encryptLetter: decryptLetter(encryptLetter(letter)) equals letter.
     * @param letter the position of the letter, between 0 and 25
     * @return the position of the replacement letter, between 0 and 25
     */
    protected abstract int decryptLetter(int letter);

    /**
     * Loops over the given text to encrypt or decrypt it.
     * @param text text to encrypt or decrypt
     * @param cryptLetter function (encryptLetter or decryptLetter) to use on the text
     * @return new text with cryptLetter applied to it
     */
    private String crypt(String text, Function<Integer, Integer> cryptLetter) {
        char[] plaintext = text.toCharArray();
        char[] ciphertext = new char[plaintext.length];
        for (int i = 0; i < plaintext.length; i++) {
            int letter = plaintext[i];
            if (letter >= 'a' && letter <= 'z') {
                ciphertext[i] = (char) (cryptLetter.apply(letter - 'a') + 'a');
            } else if (letter >= 'A' && letter <= 'Z') {
                ciphertext[i] = (char) (cryptLetter.apply(letter - 'A') + 'A');
            } else {
                ciphertext[i] = (char) letter;
            }
        }
        return new String(ciphertext);
    }

    /**
     * Encrypts a given plaintext.
     * @param plaintext readable text to encrypt
     * @return encrypted ciphertext
     */
    @Override
    public String encrypt(String plaintext) {
        return crypt(plaintext, this::encryptLetter);
    }

    /**
     * Decrypts a given ciphertext.
     * @param ciphertext unreadable text to decrypt
     * @return decrypted plaintext
     */
    @Override
    public String decrypt(String ciphertext) {
        return crypt(ciphertext, this::decryptLetter);
    }
}