package ss.week3.password;

/**
 * Accepts if a minimum password length is met.
 */
public class MinLength implements PasswordRule{
    private final int n;
    public MinLength(int n) {
        this.n = n;
    }

    /**
     * Returns the length requirement.
     * @return minimum length of the password
     */
    public int getLength() {
        return n;
    }

    @Override
    public boolean accepts(String password) {
        return password.length() >= n;
    }

    @Override
    public int minimumLength() {
        return n;
    }
}