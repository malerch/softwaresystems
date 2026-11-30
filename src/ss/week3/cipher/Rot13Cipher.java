package ss.week3.cipher;

/**
 * Class for a rot13 caesar cipher.
 * Decryption and encryption are the same since the shift is half the length of the alphabet.
 * (A shift 13 in either direction will yield the same result)
 */
public class Rot13Cipher extends CaesarCipher {
    public Rot13Cipher() {
        super(13);
    }

    /**
     * Decrypts a text in rot13 cipher.
     * @param args commandline args (unused)
     */
    public static void main(String[] args) {
        System.out.println(new Rot13Cipher().decrypt("Uryyb, Jbeyq!"));
    }
}