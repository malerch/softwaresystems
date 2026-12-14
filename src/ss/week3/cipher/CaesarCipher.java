package ss.week3.cipher;

/**
 * Class for a Caesar cipher implementing the cipher interface.
 */
public class CaesarCipher extends LetterCipher {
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

    @Override
    protected int encryptLetter(int letter) {
        return (letter + shift) % 26;
    }

    @Override
    protected int decryptLetter(int letter) {
        return (letter + (26 - shift)) % 26;
    }
}