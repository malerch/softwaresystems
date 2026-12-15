package ss.week3.password;

import ss.week3.password.PasswordRule;

/**
 * Accepts if password has a digit.
 */
public class HasDigit implements PasswordRule {
    @Override
    public boolean accepts(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int minimumLength() {
        return 0;
    }
}