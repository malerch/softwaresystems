package ss.week3.cipher;

/**
 * Interface for ciphers, which turn readable plaintext into unreadable ciphertext.
 * Every cipher must guarantee that decrypting an encrypted text gives back the original plaintext.
 */
interface Cipher {
    /**
     * Encrypts a given plaintext.
     * @param plaintext readable text to encrypt
     * @return encrypted ciphertext
     */
    public String encrypt(String plaintext);

    /**
     * Decrypts a given ciphertext.
     * @param ciphertext unreadable text to decrypt
     * @return decrypted plaintext
     */
    public String decrypt(String ciphertext);
}