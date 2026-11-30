package ss.week3.nim.players;

import ss.week3.nim.players.ComputerPlayer;

public class RandomPlayer extends ComputerPlayer {
    public RandomPlayer(String name) {
        super(name);
    }

    @Override
    protected int chooseAmount(int pile) {
        return randomAmount(pile);
    }
}