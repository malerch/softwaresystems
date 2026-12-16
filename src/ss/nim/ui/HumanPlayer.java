package ss.nim.ui;

import java.util.Scanner;
import ss.nim.model.AbstractPlayer;
import ss.nim.model.NimGame;
import ss.nim.model.NimMove;

public class HumanPlayer extends AbstractPlayer {
    private Scanner in;

    protected HumanPlayer(String name, Scanner in) {
        super(name);
        this.in = in;
    }

    @Override
    protected NimMove chooseMove(NimGame game) {
        NimMove move = null;
        while (!game.isValidMove(move) || move == null) {
            System.out.println("Type a pile and a number of matches");
            try {
                int pile = Integer.parseInt(in.next());
                int amount = Integer.parseInt(in.next());
                move = new NimMove(pile, amount);
            } catch (NumberFormatException e) {
                System.out.println("That is not a number");
            }
        }

        return move;
    }
}