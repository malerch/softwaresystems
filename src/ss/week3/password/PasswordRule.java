package ss.week3.password;

public interface PasswordRule {
    /**
     * Returns whether the rule accepts a password.
     * @param password the password being checked
     * @return true if the password is accepted, false otherwise
     */
    public boolean accepts(String password);

    /**
     * Returns the minimum length of the rule.
     * @return rule's minimum length
     */
    public int minimumLength();
}