package ss.nim.model;

public class NimMove {
    private final int pile;
    private final int numMatches;


    public NimMove(int pile, int numMatches) {
        this.pile = pile;
        this.numMatches = numMatches;
    }

    /**
     * Returns the number of matches being taken in the move.
     * @return number of matches being taken
     */
    public int getNumMatches() {
        return numMatches;
    }

    /**
     * Returns the index of the pile being taken from in the move.
     * @return pile being taken from
     */
    public int getPile() {
        return pile;
    }

    @Override
    public String toString() {
        return String.format("take %d from pile %d", numMatches, pile);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof NimMove)) { return false; }
        return pile == ((NimMove) obj).getPile() && numMatches == ((NimMove) obj).getNumMatches();
    }

    @Override
    public int hashCode() {
        return 31 * pile + numMatches;
    }
}