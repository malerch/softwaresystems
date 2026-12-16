package ss.week3.fraction;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/** Tests the fractions class. */
public class FractionTest {
    /**
     * Tests that fractions are converted to lowest terms.
     */
    @Test
    public void testLowestTerms() {
        assertEquals(
                new Fraction(2, -4),
                new Fraction(-1, 2)
        );
    }

    /**
     * Tests that negative denominators are handled as expected.
     */
    @Test
    public void testNegativeDenominators() {
        assertEquals(
                new Fraction(-1, 2),
                new Fraction(1, -2)
        );
    }

    /**
     * Tests addition of two fractions.
     */
    @Test
    public void testPlus() {
        assertEquals(
                new Fraction(1, 2),
                new Fraction(1, 6).plus(new Fraction(1, 3))
        );
    }

    /**
     * Tests equality of identical fractions.
     */
    @Test
    public void testEquals() {
        assertEquals(
                new Fraction(1, 2),
                new Fraction(1, 2)
        );
        assertEquals(
                new Fraction(1, 2),
                (Object) new Fraction(1, 2)
        );
    }

    /**
     * Tests that different fractions are not equal.
     */
    @Test
    public void testNotEqualDifferentFractions() {
        assertNotEquals(
                new Fraction(1, 2),
                new Fraction(1, 3)
        );
    }

    /**
     * Tests that a fraction doesn't equal null.
     */
    @Test
    public void testNotEqualNull() {
        assertNotEquals(
                new Fraction(1, 6),
                null
        );
    }

    /** Tests that a fraction doesn't equal a string. */
    @Test
    public void testNotEqualString() {
        assertNotEquals(
                new Fraction(2, 7),
                "2/7"
        );
    }

    /** Tests that the hash codes of two identical strings are equal. */
    @Test
    public void testEqualHashCodes() {
        assertEquals(
                new Fraction(4, 5).hashCode(),
                new Fraction(4, 5).hashCode()
        );
    }

    /** Tests fraction comparisons. */
    @Test
    public void testCompareTo() {
        assertEquals(-1, new Fraction(-1, 2).compareTo(
                new Fraction(1, 3)
        ));
        assertEquals(0, new Fraction(2, 4).compareTo(
                new Fraction(1, 2)
        ));
    }
}