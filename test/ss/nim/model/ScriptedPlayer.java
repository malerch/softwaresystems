package ss.nim.model;

import java.util.List;
import ss.nim.model.NimGame;
import ss.nim.model.NimMove;
import ss.nim.model.Player;

public class ScriptedPlayer implements Player {
    private final String name;
    private final List<NimMove> moves;
    private int currentMove;

    public ScriptedPlayer(String name, List<NimMove> moves) {
        this.name = name;
        this.moves = moves;
        currentMove = 0;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public NimMove determineMove(NimGame game) {
        NimMove nextMove = moves.get(currentMove);
        currentMove++;
        return nextMove;
    }
}