package ss.week3.nim.players;

import ss.week3.nim.players.ComputerPlayer;

public class SmartPlayer extends ComputerPlayer {
    public SmartPlayer(String name) {
        super(name);
    }

    @Override
    protected int chooseAmount(int pile) {
        if (pile % 4 == 0) {
            return randomAmount(pile);
        }
        return pile % 4;
    }

    @Override
    public String toString() {
        return super.toString() + " (smart)";
    }
}