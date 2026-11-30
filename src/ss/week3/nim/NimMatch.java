package ss.week3.nim;

/**
 * A match of Nim between two players. The match asks the player whose turn
 * it is how many matches to take, until the game is over.
 */
public class NimMatch {
    /** The two players; players[0] begins. */
    private final NimPlayer[] players;
    /** The state of the game. */
    private final NimGame game;

    /**
     * Creates a match. The first player begins.
     * @param first the player who begins
     * @param second the other player
     * @param pile the number of matches at the start; at least 1
     */
    public NimMatch(NimPlayer first, NimPlayer second, int pile) {
        players = new NimPlayer[] {first, second};
        game = new NimGame(pile);
    }

    /**
     * Plays the match until the game is over. The winner gets a win.
     * @param verbose whether to print every move
     * @return the winner
     */
    public NimPlayer play(boolean verbose) {
        while (!game.isOver()) {
            int current = game.getCurrentPlayer();
            NimPlayer player = players[current];
            // takeTurn always returns an amount that follows the rules
            int amount = player.takeTurn(game.getPile());
            game.doMove(current, amount);
            if (verbose) {
                System.out.println(player.getName() + " takes " + amount
                        + ", " + game.getPile() + " left");
            }
        }
        NimPlayer winner = players[game.getWinner()];
        winner.recordWin();
        if (verbose) {
            System.out.println(winner.getName() + " wins!");
        }
        return winner;
    }
}
