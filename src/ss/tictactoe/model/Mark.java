package ss.tictactoe.model;

/**
 * Represents a mark in the Tic Tac Toe game. There are three possible values:
 * Mark.XX, Mark.OO and Mark.EMPTY.
 * Module 2 lab assignment
 */
public enum Mark {
    
    EMPTY, XX, OO;

    /**
     * Returns the other mark.
     * @return the other mark if this mark is not EMPTY, or EMPTY otherwise
     */
    //@ ensures this == XX ==> \result == OO;
    //@ ensures this == OO ==> \result == XX;
    //@ ensures this == EMPTY ==> \result == EMPTY;
    public Mark other() {
        if (this == XX) {
            return OO;
        } else if (this == OO) {
            return XX;
        } else {
            return EMPTY;
        }
    }
}
