package ss.week3.nim.players;

import java.util.Scanner;
import ss.week3.nim.NimPlayer;

public class HumanPlayer extends NimPlayer {
    private Scanner in;

    public HumanPlayer(String name, Scanner in) {
        super(name);
        this.in = in;
    }

    @Override
    protected int chooseAmount(int pile) {
        System.out.printf("%d matches remaining.", pile);
        String input;
        while (!in.hasNextInt()) {
            input = in.next();
        }
        return 0;
    }
}