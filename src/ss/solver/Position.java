package ss.solver;

import java.util.List;

/**
 * A position in a game for two players who take turns, in which both
 * players know everything about the position (no dice, no hidden cards),
 * such as Nim. A position does not change: a move gives a new position.
 * @param <M> the type of the moves
 */
public interface Position<M> {
    /**
     * Returns the moves that the player to move can make.
     * @return the valid moves; empty if the game is over
     */
    List<M> getValidMoves();

    /**
     * Returns the position after the player to move has made the given
     * move. This position does not change.
     * @param move a valid move
     * @return the new position, in which the other player is to move
     */
    Position<M> play(M move);

    /**
     * Returns whether the game is over.
     * @return true if the game is over
     */
    //@ pure
    boolean isOver();

    /**
     * Returns the result of a finished game for the player who would be to
     * move now: 1 if that player has won, 0 for a draw, and -1 if that
     * player has lost.
     * @return 1, 0 or -1
     */
    //@ requires isOver();
    int result();
}
