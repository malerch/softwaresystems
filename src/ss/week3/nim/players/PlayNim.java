package ss.week3.nim.players;

import java.util.Scanner;
import ss.week3.nim.NimMatch;

/**
 * Class for a game of nim.
 */
public class PlayNim {

    /**
     * Plays a game of nim.
     * @param args commandline arguments (unused)
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HumanPlayer player1 = new HumanPlayer("Max", in);
        HumanPlayer player2 = new HumanPlayer("Seraphine", in);
        NimMatch match = new NimMatch(player1, player2, 15);
        match.play(true);
    }
}