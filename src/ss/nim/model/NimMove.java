package ss.nim.model;

//@ pure
public class NimMove {
    private final int pile;
    private final int amount;


    public NimMove(int pile, int numMatches) {
        this.pile = pile;
        this.amount = numMatches;
    }

    /**
     * Returns the number of matches being taken in the move.
     * @return number of matches being taken
     */
    /*@ pure @*/
    public int getAmount() {
        return amount;
    }

    /**
     * Returns the index of the pile being taken from in the move.
     * @return pile being taken from
     */
    /*@ pure @*/
    public int getPile() {
        return pile;
    }

    @Override
    public String toString() {
        return String.format("take %d from pile %d", amount, pile);
    }

    /*@ pure @*/
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof NimMove)) { return false; }
        return pile == ((NimMove) obj).getPile() && amount == ((NimMove) obj).getAmount();
    }

    @Override
    public int hashCode() {
        return 31 * pile + amount;
    }
}