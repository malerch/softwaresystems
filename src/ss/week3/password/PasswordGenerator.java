package ss.week3.password;

/**
 * Generates random passwords that satisfy a password rule.
 */
public class PasswordGenerator {
    /** The characters that generated passwords consist of. */
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyz"
            + "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0123456789" + "!?#$&*+-=";
    /** The number of candidates to try before giving up. */
    public static final int MAX_ATTEMPTS = 10000;

    /** The length of generated passwords, unless a rule needs more. */
    private final int defaultLength;

    /**
     * Creates a password generator.
     * @param defaultLength the length of generated passwords, unless a
     *                      rule needs longer ones
     */
    public PasswordGenerator(int defaultLength) {
        this.defaultLength = defaultLength;
    }

    /**
     * Returns a random string of the given length.
     * @param length the length of the string
     * @return a random string of length characters
     */
    public String randomCandidate(int length) {
        String candidate = "";
        for (int i = 0; i < length; i++) {
            int index = (int) (Math.random() * CHARACTERS.length());
            candidate = candidate + CHARACTERS.charAt(index);
        }
        return candidate;
    }

    /**
     * Returns a random password that the rule accepts. The password is as
     * long as the default length or the minimum length of the rule,
     * whichever is larger. Gives up after MAX_ATTEMPTS candidates.
     * @param rule the rule the password must satisfy
     * @return a password that rule accepts, or null if none was found
     *         within MAX_ATTEMPTS candidates of that length (which does
     *         not prove that no such password exists)
     */
    public String generate(PasswordRule rule) {
        int length = Math.max(defaultLength, rule.minimumLength());
        for (int i = 0; i < MAX_ATTEMPTS; i++) {
            String passwordCandidate = randomCandidate(length);
            if (rule.accepts(passwordCandidate)) {
                return passwordCandidate;
            }
        }
        return null;
    }
}
