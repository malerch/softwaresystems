package ss.nim.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import ss.nim.model.NimMatch;

public class NimTUI {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Name of player 1: ");
        String first = in.next();
        System.out.print("Name of player 2: ");
        String second = in.next();

        NimMatch match = new NimMatch(
                new HumanPlayer(first, in),
                new HumanPlayer(second, in),
                List.of(3, 4, 5)
        );
        match.play(true);
    }
}