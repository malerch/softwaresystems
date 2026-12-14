package ss.week3.cipher;

/**
 * Class for an Atbash cipher implementing the cipher interface.
 */
public class AtbashCipher extends LetterCipher {
    public static void main(String[] args) {
        System.out.println(new AtbashCipher().decrypt("Kiltiznnrmt rh ufm"));
    }

    @Override
    protected int encryptLetter(int letter) {
        return 25 - letter;
    }

    @Override
    protected int decryptLetter(int letter) {
        return encryptLetter(letter);
    }
}