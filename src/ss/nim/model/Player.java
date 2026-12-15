package ss.nim.model;

/**
 * A player of Nim.
 */
public interface Player {
    /**
     * Returns the name of this player.
     * @return the name
     */
    //@ pure
    String getName();

    /**
     * Determines the next move of this player.
     * @param game the game; it is this player's turn, and the game is not
     *             over
     * @return a move that is valid in game
     */
    //@ requires !game.isOver();
    //@ ensures game.isValidMove(\result);
    NimMove determineMove(NimGame game);
}
