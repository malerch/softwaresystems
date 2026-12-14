package ss.week3.cipher;

/**
 * Class for a chained cipher, which encrypts and decrypts a message with a chain of ciphers.
 */
public class ChainedCipher implements Cipher {
    private final Cipher[] ciphers;

    public ChainedCipher(Cipher[] ciphers) {
        this.ciphers = ciphers;
    }

    /**
     * Encrypts a plaintext in the cipher by applying each cipher's encrypt in order.
     * @param plaintext readable text to encrypt
     * @return encrypted ciphertext
     */
    @Override
    public String encrypt(String plaintext) {
        String ciphertext = plaintext;
        for (Cipher cipher : ciphers) {
            ciphertext = cipher.encrypt(ciphertext);
        }

        return ciphertext;
    }

    /**
     * Decrypts a ciphertext in the cipher by applying each cipher's decrypt in reverse order.
     * @param ciphertext unreadable text to decrypt
     * @return decrypted plaintext
     */
    @Override
    public String decrypt(String ciphertext) {
        String plaintext = ciphertext;
        for (int i = ciphers.length - 1; i >= 0; i--) {
            plaintext = ciphers[i].decrypt(plaintext);
        }
        return plaintext;
    }
}