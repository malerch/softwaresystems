package ss.week3.nim;

import ss.week3.nim.NimPlayer;

public class ScriptedPlayer extends NimPlayer {
    private final int[] amounts;
    private int currentAmount;

    public ScriptedPlayer(String name, int[] amounts) {
        super(name);
        this.amounts = amounts;
        this.currentAmount = 0;
    }

    /**
     * Each call returns the next amount from amounts.
     * @param pile number of matches in the pile
     * @return the next amount chosen
     */
    @Override
    protected int chooseAmount(int pile) {
        int amount = amounts[currentAmount];
        currentAmount++;
        return amount;
    }
}

