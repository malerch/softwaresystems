package ss.week3.cipher;

public class AtbashCipher implements Cipher {
    public static void main(String[] args) {
        System.out.println(new AtbashCipher().decrypt("Kiltiznnrmt rh ufm"));
    }

    public char mirrorChar(char c) {
        if (c >= 'a' && c <= 'z') {
            return (char) ('z' - c + 'a');
        } else if (c >= 'A' && c <= 'Z') {
            return (char) ('Z' - c + 'A');
        }
        return c;
    }

    public String encrypt(String text) {
        char[] plaintext = text.toCharArray();
        char[] ciphertext = new char[plaintext.length];
        for (int i = 0; i < plaintext.length; i++) {
            ciphertext[i] = mirrorChar(plaintext[i]);
        }
        return new String(ciphertext);
    }

    public String decrypt(String text) {
        return encrypt(text);
    }
}