package ss.nim.model;

import java.util.ArrayList;
import java.util.List;
import ss.week3.nim.NimPlayer;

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

    private /*@ spec_public @*/ List<Integer> piles;
    private /*@ spec_public @*/ int currentPlayer;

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
    public NimGame(List<Integer> piles, int currentPlayer) {
        this.piles = new ArrayList<>(piles);
        this.currentPlayer = currentPlayer;
    }

    public NimGame(List<Integer> piles) {
        this(piles, 0);
    }

    /**
     * Returns the number of matches in each pile, as a copy: changing the
     * returned list does not change the game.
     * @return the number of matches in each pile
     */
    //@ spec_pure
    public List<Integer> getPiles() {
        return new ArrayList<>(piles);
    }

    /**
     * Returns the player whose turn it is. After the last move, this is
     * the winner.
     * @return 0 or 1
     */
    //@ pure
    public int getCurrentPlayer() {
        return currentPlayer;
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
        for (int pile : piles) {
            if (pile > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the winner: the player who took the last match.
     * @return the winner, or -1 if the game is not over
     */
    //@ ensures isOver() ==> \result == getCurrentPlayer();
    //@ ensures !isOver() ==> \result == -1;
    //@ pure
    public int getWinner() {
        if (!isOver()) {
            return -1;
        }
        return currentPlayer;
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
        return getValidMoves().contains(move);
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
        List<NimMove> validMoves = new ArrayList<>();
        for (int i = 0; i < piles.size(); i++) {
            for (int j = 1; j <= piles.get(i); j++) {
                validMoves.add(new NimMove(i, j));
            }
        }
        return validMoves;
    }

    /**
     * Makes the given move for the current player. Then it is the other
     * player's turn, unless the game is over.
     * @param move the move; it must be valid
     */
    /*@
      @ requires move != null;
      @ requires isValidMove(move);
      @ ensures piles.get(move.getPile()) == \old(piles).get(move.getPile()) - move.getAmount();
      @ ensures (\forall int i; i > 0 & i < piles.size() & i != move.getPile();
      @ \old(piles).get(i) == piles.get(i));
      @ ensures \old(piles).size() == piles.size();
      @ ensures !isOver() ==> \old(currentPlayer) == 1 - currentPlayer;
      @ ensures isOver() ==> getWinner() == currentPlayer;
      @*/
    public void doMove(NimMove move) {
        piles.set(move.getPile(), piles.get(move.getPile()) - move.getAmount());
        if (!isOver()) {
            currentPlayer = 1 - currentPlayer;
        }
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
        return new NimGame(piles, currentPlayer);
    }

    /**
     * Returns the piles, for example "pile 0: 3, pile 1: 0, pile 2: 5".
     * @return a description of the piles
     */
    @Override
    public String toString() {
        List<Integer> piles = getPiles();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < piles.size(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append("pile ").append(i).append(": ").append(piles.get(i));
        }
        return result.toString();
    }
}
