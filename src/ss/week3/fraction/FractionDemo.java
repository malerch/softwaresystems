package ss.week3.fraction;

/**
 * Tries out equality of fractions.
 */
public class FractionDemo {
    /**
     * Returns whether the array contains an object that is equal to x.
     * @param objects the array to search
     * @param x the object to look for
     * @return true if some element of objects equals x
     */
    public static boolean contains(Object[] objects, Object x) {
        for (int i = 0; i < objects.length; i++) {
            if (objects[i].equals(x)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Compares some fractions.
     * @param args not used
     */
    public static void main(String[] args) {
        Fraction half = new Fraction(1, 2);
        Fraction twoQuarters = new Fraction(2, 4);
        Fraction sum = new Fraction(1, 6).plus(new Fraction(1, 3));
        Fraction[] fractions = {new Fraction(2, 3), half};

        System.out.println(twoQuarters + " and " + sum);
        System.out.println(half == twoQuarters);
        System.out.println(half.equals(twoQuarters));
        System.out.println(half.equals(sum));
        System.out.println(contains(fractions, twoQuarters));
    }
}
