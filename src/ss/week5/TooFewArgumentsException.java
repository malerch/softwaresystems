package ss.week5;

/**
 * Thrown when one of the two arguments of the program is missing.
 */
public class TooFewArgumentsException extends WrongArgumentException {
    /**
     * Returns the message for the user.
     * @return the message
     */
    @Override
    public String getMessage() {
        return "error: too few command line arguments";
    }
}
