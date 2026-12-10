package ss.tictactoe.model;

/**
 * Board for the Tic Tac Toe game.
 */
public class Board {
    /**
     * Dimension of the board, i.e., if set to 3, the board has 3 rows and 3 columns.
     */
    public static final int DIM = 3;
    private static final String DELIM = "     ";
    private static final String[] NUMBERING = {" 0 | 1 | 2 ", "---+---+---",
        " 3 | 4 | 5 ", "---+---+---", " 6 | 7 | 8 "};
    private static final String LINE = NUMBERING[1];

    /**
     * The DIM by DIM fields of the Tic Tac Toe board. See NUMBERING for the
     * coding of the fields.
     */
    private /*@ spec_public */ Mark[] fields;

    // -- Constructors -----------------------------------------------
    /**
     * Creates an empty board.
     */
    //@ ensures (\forall int i; (i >= 0 && i < DIM*DIM); fields[i] == Mark.EMPTY);
    public Board() {
    	 // TODO: implement
    }

    /**
     * Creates a deep copy of this field.
     */
    /*@ ensures \result != this;
     ensures (\forall int i; (i >= 0 && i < DIM*DIM); \result.fields[i] == this.fields[i]);
     @*/
    public Board deepCopy() {
    	 // TODO: implement
         return null;
    }

    /**
     * Calculates the index in the linear array of fields from a (row, col)
     * pair.
     * @return the index belonging to the (row,col)-field
     */
    /*@ requires row >= 0 && row < DIM;
    requires col >= 0 && col < DIM;
     @*/
    //@ pure
    public int index(int row, int col) {
    	 // TODO: implement
         return 0;
    }

    /**
     * Returns true if index is a valid index of a field on the board.
     * @return true if 0 <= index < DIM*DIM
     */
    //@ ensures \result <==> (index >= 0 && index < DIM*DIM);
    //@ pure
    public boolean isField(int index) {
    	 // TODO: implement
         return false;
    }

    /**
     * Returns true if the (row,col) pair refers to a valid field on the board.
     * @return true if 0 <= row < DIM && 0 <= col < DIM
     */
    //@ ensures \result <==> (row >= 0 && row < DIM && col >= 0 && col < DIM);
    //@ pure
    public boolean isField(int row, int col) {
    	 // TODO: implement
         return false;
    }

    /**
     * Returns the content of the field i.
     * @param i the number of the field (see NUMBERING)
     * @return the mark on the field
     */
    /*@ requires isField(i);
    ensures \result == Mark.EMPTY || \result == Mark.OO || \result == Mark.XX;
     @*/
    //@ spec_pure
    public Mark getField(int i) {
    	 // TODO: implement
         return null;
    }

    /**
     * Returns the content of the field referred to by the (row,col) pair.
     * @param row the row of the field
     * @param col the column of the field
     * @return the mark on the field
     */
    /*@ requires isField(row, col);
    ensures \result == Mark.EMPTY || \result == Mark.OO || \result == Mark.XX;
     @*/
    //@ spec_pure
    public Mark getField(int row, int col) {
    	 // TODO: implement
         return null;
    }

    /**
     * Returns true if the field i is empty.
     * @param i the index of the field (see NUMBERING)
     * @return true if the field is empty
     */
    /*@ requires isField(i);
    ensures \result <==> (getField(i) == Mark.EMPTY);
     @*/
    //@ pure
    public boolean isEmptyField(int i) {
    	 // TODO: implement
         return false;
    }

    /**
     * Returns true if the field referred to by the (row,col) pair is empty.
     * @param row the row of the field
     * @param col the column of the field
     * @return true if the field is empty
     */
    /*@ requires isField(row, col);
    ensures \result <==> (getField(row, col) == Mark.EMPTY);
     @*/
    //@ pure
    public boolean isEmptyField(int row, int col) {
    	 // TODO: implement
         return false;
    }

    /**
     * Tests if the whole board is full.
     * @return true if all fields are occupied
     */
    //@ ensures \result <==> (\forall int i; (i >= 0 && i < DIM*DIM); fields[i] == Mark.XX || fields[i] == Mark.OO);
    //@ pure
    public boolean isFull() {
    	 // TODO: implement
         return false;
    }

    /**
     * Returns true if the game is over. The game is over when there is a winner
     * or the whole board is full.
     * @return true if the game is over
     */
    //@ ensures \result <==> (isFull() || hasWinner());
    //@ pure
    public boolean gameOver() {
    	 // TODO: implement
         return false;
    }

    /**
     * Checks whether there is a row which is full and only contains the mark
     * m.
     * @param m the Mark of interest
     * @return true if there is a row controlled by m
     */
    //@ pure
    public boolean hasRow(Mark m) {
    	 // TODO: implement
         return false;
    }

    /**
     * Checks whether there is a column which is full and only contains the mark
     * m.
     * @param m the Mark of interest
     * @return true if there is a column controlled by m
     */
    //@ pure
    public boolean hasColumn(Mark m) {
    	 // TODO: implement
         return false;
    }

    /**
     * Checks whether there is a diagonal which is full and only contains the
     * mark m.
     * @param m the Mark of interest
     * @return true if there is a diagonal controlled by m
     */
    //@ pure
    public boolean hasDiagonal(Mark m) {
    	 // TODO: implement
         return false;
    }

    /**
     * Checks if the mark m has won. A mark wins if it controls at
     * least one row, column or diagonal.
     * @param m the mark of interest
     * @return true if the mark has won
     */
    /*@ requires m == Mark.XX || m == Mark.OO;
    ensures \result <==> (hasRow(m) || hasColumn(m) || hasDiagonal(m));
     @*/
    //@ pure
    public boolean isWinner(Mark m) {
    	 // TODO: implement
         return false;
    }

    /**
     * Returns true if the game has a winner. This is the case when one of the
     * marks controls at least one row, column or diagonal.
     * @return true if the board has a winner.
     */
    //@ ensures \result <==> (isWinner(Mark.XX) || isWinner(Mark.OO));
    //@ pure
    public boolean hasWinner() {
    	 // TODO: implement
         return false;
    }

    /**
     * Returns a String representation of this board. In addition to the current
     * situation, the String also shows the numbering of the fields.
     *
     * @return the game situation as String
     */
    public String toString() {
        String s = "";
        for (int i = 0; i < DIM; i++) {
            String row = "";
            row = rowToString(row, i);
            s = s + row + DELIM + NUMBERING[i * 2];
            if (i < DIM - 1) {
                s = s + "\n" + LINE + DELIM + NUMBERING[i * 2 + 1] + "\n";
            }
        }
        return s;
    }

    private String rowToString(String row, int i) {
        for (int j = 0; j < DIM; j++) {
            row += " " + getField(i, j).toString().substring(0, 1)
                    .replace("E", " ") + " ";
            if (j < DIM - 1) {
                row = row + "|";
            }
        }
        return row;
    }

    /**
     * Empties all fields of this board (i.e., let them refer to the value
     * Mark.EMPTY).
     */
    //@ ensures (\forall int i; (i >= 0 && i < DIM*DIM); fields[i] == Mark.EMPTY);
    public void reset() {
    	 // TODO: implement
    }

    /**
     * Sets the content of field i to the mark m.
     * @param i the field number (see NUMBERING)
     * @param m the mark to be placed
     */
    /*@ requires isField(i);
    ensures getField(i) == m;
     @*/
    public void setField(int i, Mark m) {
    	 // TODO: implement
    }

    /**
     * Sets the content of the field represented by
     * the (row,col) pair to the mark m.
     * @param row the field's row
     * @param col the field's column
     * @param m the mark to be placed
     */
    /*@ requires isField(row, col);
    ensures getField(row, col) == m;
     @*/
    public void setField(int row, int col, Mark m) {
    	 // TODO: implement
    }
}
