package ss.week3.nim;

/**
 * Class for a player of nim.
 */
public abstract class NimPlayer {
    private final String name;
    private int numWins;

    protected NimPlayer(String name) {
        this.name = name;
        numWins = 0;
    }

    /**
     * Returns the player's name.
     * @return player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the number of the player's wins.
     * @return number of wins
     */
    public int getWins() {
        return numWins;
    }

    @Override
    public String toString() {
        return name;
    }

    /**
     * Adds a win to the player.
     */
    void recordWin() {
        numWins++;
    }

    /**
     * Returns how many matches the player takes.
     * @param pile amount of matches in the pile
     * @return amount of matches the player takes
     */
    public final int takeTurn(int pile) {
        int amount = chooseAmount(pile);
        if (amount < 1 || amount > 3 || amount > pile) {
            return 1;
        }
        return amount;
    }

    /**
     * Decides how many matches to take.
     * @param pile number of matches in the pile
     * @return number of matches to take
     */
    protected abstract int chooseAmount(int pile);
}