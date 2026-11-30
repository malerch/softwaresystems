package ss.week3.cipher;

/**
 * Class for an Atbash cipher implementing the cipher interface.
 */
public class AtbashCipher implements Cipher {
    public static void main(String[] args) {
        System.out.println(new AtbashCipher().decrypt("Kiltiznnrmt rh ufm"));
    }

    /**
     * Returns the letter at the "opposite" position in the alphabet.
     * @param c letter to mirror
     * @return mirrored letter
     */
    public char mirrorChar(char c) {
        if (c >= 'a' && c <= 'z') {
            return (char) ('z' - c + 'a');
        } else if (c >= 'A' && c <= 'Z') {
            return (char) ('Z' - c + 'A');
        }
        return c;
    }

    /**
     * Encrypt a given plaintext in atbash cipher.
     * @param text readable text to encrypt
     * @return encrypted ciphertext
     */
    public String encrypt(String text) {
        char[] plaintext = text.toCharArray();
        char[] ciphertext = new char[plaintext.length];
        for (int i = 0; i < plaintext.length; i++) {
            ciphertext[i] = mirrorChar(plaintext[i]);
        }
        return new String(ciphertext);
    }

    /**
     * Decrypt a given ciphertext in atbash cipher. Logic is the same as encryption.
     * @param text unreadable text to decrypt
     * @return decrypted plaintext
     */
    public String decrypt(String text) {
        return encrypt(text);
    }
}