package ss.week4;

import java.util.HashSet;
import java.util.Set;

import ss.week3.fraction.Fraction;

/**
 * Shows how a HashSet uses equals and hashCode, with the fractions of
 * week 3.
 */
public class HashSetDemo {
    /**
     * Puts 1/2 and 2/4 in a set, and asks whether the set contains 3/6.
     * @param args not used
     */
    public static void main(String[] args) {
        Set<Fraction> set = new HashSet<>();
        set.add(new Fraction(1, 2));
        set.add(new Fraction(2, 4));
        System.out.println("Number of fractions in the set: " + set.size());
        System.out.println("The set contains 3/6: "
                + set.contains(new Fraction(3, 6)));
    }
}
