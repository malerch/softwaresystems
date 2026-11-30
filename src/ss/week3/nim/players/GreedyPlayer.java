package ss.week3.nim.players;

import ss.week3.nim.players.ComputerPlayer;

public class GreedyPlayer extends ComputerPlayer {

    public GreedyPlayer(String name) {
        super(name);
    }

    @Override
    protected int chooseAmount(int pile) {
        return Math.min(3, pile);
    }
}