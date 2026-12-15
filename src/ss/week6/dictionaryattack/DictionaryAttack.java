package ss.week6.dictionaryattack;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A dictionary attack on a leaked password file, in which the password of
 * every user is stored as an MD5 hash, without a salt.
 */
public class DictionaryAttack {
    /** For each user, the hex-encoded MD5 hash of their password. */
    private final Map<String, String> passwordHashes = new HashMap<>();

    /**
     * Reads a password file, in which each line has the form "user: hash".
     * @param filename the name of the password file
     * @throws IOException if the file cannot be read
     */
    public DictionaryAttack(String filename) throws IOException {
        for (String line : Files.readAllLines(Path.of(filename))) {
            String[] parts = line.split(": ");
            if (parts.length == 2) {
                passwordHashes.put(parts[0], parts[1]);
            }
        }
    }

    /**
     * Returns the MD5 hash of a password, hex-encoded: 32 hexadecimal
     * digits.
     * @param password the password
     * @return the hash of the password
     */
    public static String hash(String password) {
        return null; // TODO
    }

    /**
     * Tries every word of a word list as a password, and returns the
     * passwords that it finds.
     * @param words the word list
     * @return for each user whose password is in the list, that password
     */
    public Map<String, String> crack(List<String> words) {
        return null; // TODO
    }

    /**
     * Cracks the leaked password file with a list of common passwords, and
     * prints the passwords that it finds.
     * @param args not used
     * @throws IOException if a file cannot be read
     */
    public static void main(String[] args) throws IOException {
        DictionaryAttack attack =
                new DictionaryAttack("test/ss/week6/LeakedPasswords.txt");
        List<String> words = Files.readAllLines(
                Path.of("test/ss/week6/commonpasswords.txt"));
        Map<String, String> found = attack.crack(words);
        for (String user : found.keySet()) {
            System.out.println(user + ": " + found.get(user));
        }
        System.out.println(found.size() + " passwords found");
    }
}
