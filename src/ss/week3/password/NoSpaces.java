package ss.week3.password;

import ss.week3.password.PasswordRule;

/**
 * Accepts if password has no spaces.
 */
public class NoSpaces implements PasswordRule {
    @Override
    public boolean accepts(String password) {
        for (char c : password.toCharArray()) {
            if (c == ' ') {
                return false;
            }
        }
        return true;
    }

    @Override
    public int minimumLength() {
        return 0;
    }
}