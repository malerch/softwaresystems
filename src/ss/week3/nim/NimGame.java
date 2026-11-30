package ss.week3.nim;

/**
 * The state of a game of Nim with one pile of matches: how many matches
 * are left, and whose turn it is. The game does not know who the players
 * are; it numbers them 0 and 1, and player 0 begins. In each turn, a player
 * takes 1, 2 or 3 matches, but not more than there are. Whoever takes the
 * last match wins.
 */
public class NimGame {
    /** The number of matches on the pile. */
    private int pile;
    /** The number (0 or 1) of the player whose turn it is. */
    private int current;

    /**
     * Creates a game. Player 0 begins.
     * @param pile the number of matches at the start; at least 1
     */
    public NimGame(int pile) {
        this.pile = pile;
        current = 0;
    }

    /**
     * Returns the number of matches on the pile.
     * @return the number of matches on the pile
     */
    public int getPile() {
        return pile;
    }

    /**
     * Returns the number of the player whose turn it is. When the game is
     * over, this is the player who took the last match.
     * @return 0 or 1
     */
    public int getCurrentPlayer() {
        return current;
    }

    /**
     * Returns whether the game is over, that is, whether the pile is empty.
     * @return true if the pile is empty
     */
    public boolean isOver() {
        return pile == 0;
    }

    /**
     * Returns the winner: the player who took the last match.
     * @return 0 or 1, or -1 if the game is not over yet
     */
    public int getWinner() {
        if (isOver()) {
            return current;
        }
        return -1;
    }

    /**
     * Returns whether a player may take a number of matches now: the game
     * is not over, it is that player's turn, and the amount is 1, 2 or 3
     * and not more than the pile.
     * @param player the number of the player, 0 or 1
     * @param amount the number of matches to take
     * @return true if the move is allowed
     */
    public boolean isValidMove(int player, int amount) {
        return !isOver() && player == current
                && amount >= 1 && amount <= 3 && amount <= pile;
    }

    /**
     * Lets a player take matches, if the move is valid; otherwise, nothing
     * happens. After a valid move that does not end the game, it is the
     * other player's turn.
     * @param player the number of the player, 0 or 1
     * @param amount the number of matches to take
     */
    public void doMove(int player, int amount) {
        if (isValidMove(player, amount)) {
            pile = pile - amount;
            if (pile > 0) {
                current = 1 - current;
            }
        }
    }
}
