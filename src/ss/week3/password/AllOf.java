package ss.week3.password;

import java.util.Arrays;
import ss.week3.password.PasswordRule;

/**
 * Accepts if password meets all of the given rules.
 */
public class AllOf implements PasswordRule {
    private final PasswordRule[] rules;

    public AllOf(PasswordRule[] rules) {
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
            if (!rule.accepts(password)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int minimumLength() {
        if (rules.length == 1) {
            return rules[0].minimumLength();
        }
        PasswordRule[] rest = Arrays.copyOfRange(rules, 1, rules.length);
        return Math.max(rules[0].minimumLength(), new AllOf(rest).minimumLength());
    }
}