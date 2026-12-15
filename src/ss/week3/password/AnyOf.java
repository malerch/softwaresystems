package ss.week3.password;

import java.util.Arrays;
import ss.week3.password.PasswordRule;

/**
 * Accepts if the password meets any of the given rules.
 */
public class AnyOf implements PasswordRule {
    private final PasswordRule[] rules;

    public AnyOf(PasswordRule[] rules) {
        this.rules = rules;
    }

    /**
     * Returns the array of rules used by the rule.
     * @return array of the rule's rules
     */
    public PasswordRule[] getRules() {
        return rules;
    }

    @Override
    public boolean accepts(String password) {
        for (PasswordRule rule : rules) {
            if (rule.accepts(password)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int minimumLength() {
        if (rules.length == 1) {
            return rules[0].minimumLength();
        }
        PasswordRule[] rest = Arrays.copyOfRange(rules, 1, rules.length);
        return Math.min(rules[0].minimumLength(), new AnyOf(rest).minimumLength());
    }
}