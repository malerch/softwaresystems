package ss.week3.fraction;

import ss.week1.Gcd;

/** Class for a fraction. */
public class Fraction implements Comparable<Fraction> {
    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        int gcd = Gcd.gcd(numerator, denominator);
        int lowestNumerator = numerator / gcd;
        int lowestDenominator = denominator / gcd;

        if (lowestDenominator < 0) {
            lowestNumerator = -lowestNumerator;
            lowestDenominator = -lowestDenominator;
        }
        this.numerator = lowestNumerator;
        this.denominator = lowestDenominator;
    }

    /**
     * Returns the numerator of the fraction.
     * @return fraction's numerator
     */
    public int getNumerator() {
        return numerator;
    }

    /**
     * Returns the denominator of the fraction.
     * @return fraction's denominator
     */
    public int getDenominator() {
        return denominator;
    }

    /**
     * Adds the fraction with another fraction and returns the result as a new fraction.
     * @param other other fraction to add
     * @return sum of the two fractions
     */
    public Fraction plus(Fraction other) {
        int sumNumerator = numerator * other.getDenominator() + other.getNumerator() * denominator;
        int sumDenominator = denominator * other.getDenominator();
        return new Fraction(sumNumerator, sumDenominator);
    }

    @Override
    public String toString() {
        return String.format("%d/%d", numerator, denominator);
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Fraction fraction) {
            return numerator == fraction.getNumerator() && denominator == fraction.getDenominator();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return 31 * numerator + denominator;
    }

    @Override
    public int compareTo(Fraction other) {
        return Integer.compare(numerator * other.denominator, denominator * other.numerator);
    }
}