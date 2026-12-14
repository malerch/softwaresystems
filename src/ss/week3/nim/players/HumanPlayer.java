package ss.week3.nim.players;

import java.util.Scanner;
import ss.week3.nim.NimPlayer;

/**
 * Class for a human nim player.
 */
public class HumanPlayer extends NimPlayer {
    private final Scanner in;

    public HumanPlayer(String name, Scanner in) {
        super(name);
        this.in = in;
    }

    /**
     * Shows how many matches there are and read the player's choice from the scanner.
     * @param pile number of matches in the pile
     * @return number of matches to take
     */
    @Override
    protected int chooseAmount(int pile) {
        System.out.printf("%d matches remaining.\n", pile);
        while (!in.hasNextInt()) {
            in.next();
        }
        return in.nextInt();
    }
}