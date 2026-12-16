package ss.nim.model;

public abstract class AbstractPlayer implements Player {
    private final String name;

    protected AbstractPlayer(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public final NimMove determineMove(NimGame game) {
        NimMove move = chooseMove(game);
        while (!game.isValidMove(move)) {
            move = game.getValidMoves().getFirst();
        }
        return move;
    }

    /**
     * Lets the player choose a move.
     * @param game current nim game
     * @return chosen move
     */
    protected abstract NimMove chooseMove(NimGame game);
}