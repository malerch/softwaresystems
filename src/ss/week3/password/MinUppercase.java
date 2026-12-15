package ss.week3.password;

import ss.week3.password.PasswordRule;

/**
 * Accepts if the password contains n or more uppercase letters.
 */
public class MinUppercase implements PasswordRule {
    private final int n;

    public MinUppercase(int n) {
        this.n = n;
    }

    public int getMinUppers() {
        return n;
    }

    @Override
    public boolean accepts(String password) {
        char[] passwordArr = password.toCharArray();
        int count = 0;
        for (char c : passwordArr) {
            if (Character.isUpperCase(c)) {
                count++;
            }
        }
        return count >= n;
    }

    @Override
    public int minimumLength() {
        return n;
    }
}