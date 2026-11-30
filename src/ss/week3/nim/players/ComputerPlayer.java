package ss.week3.nim.players;

import ss.week3.nim.NimPlayer;

public abstract class ComputerPlayer extends NimPlayer {

    public ComputerPlayer(String name) {
        super(name);
    }

    protected int randomAmount(int pile) {
        return (int) Math.ceil(3 * Math.random());
    }
}