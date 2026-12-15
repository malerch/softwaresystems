package ss.nim.model;

import java.util.List;

/**
 * A game of Nim with several piles of matches. Two players, 0 and 1, take
 * turns; player 0 begins. A move takes at least one match from one pile.
 * The player who takes the last match wins.
 */
public class NimGame {
    //@ public invariant (\forall int i; 0 <= i && i < getPiles().size();
    //@                   getPiles().get(i) >= 0);
    //@ public invariant getCurrentPlayer() == 0
    //@         || getCurrentPlayer() == 1;

    /**
     * Creates a game with the given piles. Player 0 begins.
     * @param piles the number of matches in each pile, all at least 0;
     *              the list is copied, so later changes to it do not
     *              affect the game
     */
    //@ requires (\forall int i; 0 <= i && i < piles.size();
    //@           piles.get(i) >= 0);
    //@ ensures getPiles().equals(piles) && getCurrentPlayer() == 0;
    //@ pure
    public NimGame(List<Integer> piles) {
        // TODO
    }

    /**
     * Returns the number of matches in each pile, as a copy: changing the
     * returned list does not change the game.
     * @return the number of matches in each pile
     */
    //@ spec_pure
    public List<Integer> getPiles() {
        return null; // TODO
    }

    /**
     * Returns the player whose turn it is. After the last move, this is
     * the winner.
     * @return 0 or 1
     */
    //@ pure
    public int getCurrentPlayer() {
        return 0; // TODO
    }

    /**
     * Returns whether the game is over, that is, whether all piles are
     * empty.
     * @return true if all piles are empty
     */
    //@ ensures \result <==> (\forall int i;
    //@         0 <= i && i < getPiles().size(); getPiles().get(i) == 0);
    //@ pure
    public boolean isOver() {
        return false; // TODO
    }

    /**
     * Returns the winner: the player who took the last match.
     * @return the winner, or -1 if the game is not over
     */
    //@ ensures isOver() ==> \result == getCurrentPlayer();
    //@ ensures !isOver() ==> \result == -1;
    //@ pure
    public int getWinner() {
        return -1; // TODO
    }

    /**
     * Returns whether the current player may make the given move: the
     * game is not over, the pile exists, and the amount is at least 1
     * and at most the number of matches in that pile.
     * @param move the move
     * @return true if the move is valid
     */
    //@ requires move != null;
    //@ ensures \result <==> !isOver()
    //@         && 0 <= move.getPile()
    //@         && move.getPile() < getPiles().size()
    //@         && 1 <= move.getAmount()
    //@         && move.getAmount() <= getPiles().get(move.getPile());
    //@ pure
    public boolean isValidMove(NimMove move) {
        return false; // TODO
    }

    /**
     * Returns all moves that the current player may make, each once.
     * @return the valid moves; empty if the game is over
     */
    //@ ensures (\forall int i; 0 <= i && i < \result.size();
    //@          isValidMove(\result.get(i)));
    //@ ensures (\forall int i, j; 0 <= i && i < j && j < \result.size();
    //@          !\result.get(i).equals(\result.get(j)));
    //@ ensures \result.size() == (\sum int i;
    //@         0 <= i && i < getPiles().size(); getPiles().get(i));
    //@ pure
    public List<NimMove> getValidMoves() {
        return null; // TODO
    }

    /**
     * Makes the given move for the current player. Then it is the other
     * player's turn, unless the game is over.
     * @param move the move; it must be valid
     */
    // TODO: JML
    public void doMove(NimMove move) {
        // TODO
    }

    /**
     * Returns a copy of this game, with the same piles and the same
     * current player. Moves in the copy do not change this game, and the
     * other way round.
     * @return a copy of this game
     */
    //@ ensures \result != this;
    //@ ensures \result.getPiles().equals(getPiles());
    //@ ensures \result.getCurrentPlayer() == getCurrentPlayer();
    //@ pure
    public NimGame deepCopy() {
        return null; // TODO
    }

    /**
     * Returns the piles, for example "pile 0: 3, pile 1: 0, pile 2: 5".
     * @return a description of the piles
     */
    @Override
    public String toString() {
        List<Integer> piles = getPiles();
        String result = "";
        for (int i = 0; i < piles.size(); i++) {
            if (i > 0) {
                result = result + ", ";
            }
            result = result + "pile " + i + ": " + piles.get(i);
        }
        return result;
    }
}
