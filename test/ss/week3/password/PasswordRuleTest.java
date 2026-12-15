package ss.week3.password;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Tests passwords for the policies to reject or accept. */
public class PasswordRuleTest {
    PasswordRule policy;
    @BeforeEach
    public void setUp() {
        PasswordRule shortWithDigit = new AllOf(new PasswordRule[] {
                new MinLength(8), new HasDigit()
        });
        PasswordRule longOrDigit = new AnyOf(new PasswordRule[] {
                new MinLength(16), shortWithDigit
        });
        policy = new AllOf(new PasswordRule[] {
                new NoSpaces(), longOrDigit
        });
    }

    /** Tests passwords that should be accepted. */
    @Test
    public void testAcceptedPasswords() {
        assertTrue(policy.accepts("123456789"));
        assertTrue(policy.accepts("qwertyuiopasdfghjklzxcvbnm"));
        assertTrue(policy.accepts("passw0rd"));
    }

    /** Tests passwords that should be rejected. */
    @Test
    public void testRejectedPasswords() {
        assertFalse(policy.accepts("pass 6789"));
        assertFalse(policy.accepts("password"));
        assertFalse(policy.accepts("pass"));
        assertFalse(policy.accepts("1234"));
        assertFalse(policy.accepts("abcdefghijk"));
    }

    /** Tests that both versions of minimumLength work the same. */
    @Test
    public void testMinimumLengthSame() {
        assertEquals(policy.minimumLength(), RuleTools.minimumLength(policy));
    }

    /** Tests that 100 generated passwords are accepted by the policy. */
    @Test
    public void test100PasswordsAccepted() {
        PasswordGenerator generator = new PasswordGenerator(0);
        for (int i = 0; i < 100; i++) {
            assertTrue(policy.accepts(generator.generate(policy)));
        }
    }

    /** Tests that the generator gives up for a rule that accepts nothing. */
    @Test
    public void testGivesUp() {
        PasswordGenerator generator = new PasswordGenerator(0);
        assertNull(generator.generate(new NeverRule()));
    }
}