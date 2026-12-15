package ss.week3.password;

import java.util.Arrays;

/** Class for rule-related utilities. */
public class RuleTools {
    /**
     * Gets the minimum length of a given password rule.
     * @param rule rule to get the minimum length of
     * @return minimum length of the given rule
     */
    public static int minimumLength(PasswordRule rule) {
        if (rule instanceof MinLength) {
            return ((MinLength) rule).getLength();
        } else if (rule instanceof HasDigit || rule instanceof NoSpaces) {
            return 0;
        } else if (rule instanceof MinUppercase) {
            return ((MinUppercase) rule).getMinUppers();
        } else if (rule instanceof AllOf) {
            PasswordRule[] rules = ((AllOf) rule).getRules();
            if (rules.length == 1) {
                return minimumLength(rules[0]);
            }
            PasswordRule[] rest = Arrays.copyOfRange(rules, 1, rules.length);
            return Math.max(minimumLength(rules[0]), minimumLength(new AllOf(rest)));
        } else if (rule instanceof AnyOf) {
            PasswordRule[] rules = ((AnyOf) rule).getRules();
            if (rules.length == 1) {
                return minimumLength(rules[0]);
            }
            PasswordRule[] rest = Arrays.copyOfRange(rules, 1, rules.length);
            return Math.min(minimumLength(rules[0]), minimumLength(new AnyOf(rest)));
        }
        return 0;
    }

    public static MinLength[] minLengthRules(PasswordRule[] rules) {
        int length = 0;
        for (PasswordRule rule : rules) {
            if (rule instanceof MinLength) {
                length++;
            }
        }
        MinLength[] minLengths = new MinLength[length];
        int i = 0;
        for (PasswordRule rule : rules) {
            if (rule instanceof MinLength) {
                minLengths[i] = (MinLength) rule;
                i++;
            }
        }
        return minLengths;
    }
}