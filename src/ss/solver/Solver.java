package ss.solver;

/**
 * Plays any game of type Position perfectly, by trying all moves (the
 * minimax algorithm). It only uses the methods of Position, so it works
 * for every game that implements that interface.
 * @param <M> the type of the moves
 */
public class Solver<M> {
    /**
     * Returns the value of a position for the player to move, if both
     * players play perfectly from there: 1 if that player can win, 0 if
     * the best they can get is a draw, and -1 if they lose whatever they
     * do.
     * @param position the position
     * @return 1, 0 or -1
     */
    public int value(Position<M> position) {
        return 0; // TODO
    }

    /**
     * Returns a best move for the player to move: a move after which the
     * value for the opponent is as low as possible.
     * @param position the position; the game is not over
     * @return a best move
     */
    public M bestMove(Position<M> position) {
        return null; // TODO
    }
}
