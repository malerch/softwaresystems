package ss.nim.model;

import java.util.List;

/**
 * A match of Nim between two players. The first player begins.
 */
public class NimMatch {
    /** The two players; the index is the player number in the game. */
    private final Player[] players;
    /** The game being played. */
    private final NimGame game;

    /**
     * Creates a match.
     * @param first the player who begins
     * @param second the other player
     * @param piles the number of matches in each pile at the start
     */
    public NimMatch(Player first, Player second, List<Integer> piles) {
        players = new Player[] {first, second};
        game = new NimGame(piles);
    }

    /**
     * Returns the game, for example to inspect it after the match.
     * @return a copy of the game
     */
    public NimGame getGame() {
        return game.deepCopy();
    }

    /**
     * Plays the match until the game is over. Each player gets a copy of
     * the game, so that a player cannot change the game itself.
     * @param verbose whether to print every move
     * @return the winner
     * @throws IllegalStateException if a player returns a move that is not
     *                               valid
     */
    public Player play(boolean verbose) {
        while (!game.isOver()) {
            Player player = players[game.getCurrentPlayer()];
            NimMove move = player.determineMove(game.deepCopy());
            if (!game.isValidMove(move)) {
                throw new IllegalStateException(player.getName()
                        + " made a move that is not valid: " + move);
            }
            game.doMove(move);
            if (verbose) {
                System.out.println(player.getName() + ": " + move
                        + " (" + game + ")");
            }
        }
        Player winner = players[game.getWinner()];
        if (verbose) {
            System.out.println(winner.getName() + " wins!");
        }
        return winner;
    }
}
