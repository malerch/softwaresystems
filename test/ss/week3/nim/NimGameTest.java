package ss.week3.nim;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the state of a game of Nim, without players.
 */
public class NimGameTest {
    /** The game under test, with 10 matches. */
    private NimGame game;

    @BeforeEach
    public void setUp() {
        game = new NimGame(10);
    }

    /** Tests the state at the start. */
    @Test
    public void testStart() {
        assertEquals(10, game.getPile());
        assertEquals(0, game.getCurrentPlayer());
        assertFalse(game.isOver());
        assertEquals(-1, game.getWinner());
    }

    /** Tests that the players take turns and that the pile shrinks. */
    @Test
    public void testTurns() {
        game.doMove(0, 2);
        assertEquals(8, game.getPile());
        assertEquals(1, game.getCurrentPlayer());
        game.doMove(1, 3);
        assertEquals(5, game.getPile());
        assertEquals(0, game.getCurrentPlayer());
    }

    /** Tests which moves are valid, and that invalid moves do nothing. */
    @Test
    public void testInvalidMoves() {
        assertTrue(game.isValidMove(0, 3));
        assertFalse(game.isValidMove(1, 2)); // not player 1's turn
        assertFalse(game.isValidMove(0, 4)); // more than 3
        assertFalse(game.isValidMove(0, 0)); // fewer than 1
        game.doMove(1, 2);
        assertEquals(10, game.getPile());
        assertEquals(0, game.getCurrentPlayer());
    }

    /** Tests that the player who takes the last match wins. */
    @Test
    public void testWinner() {
        game.doMove(0, 3);
        game.doMove(1, 3);
        game.doMove(0, 2);
        assertFalse(game.isValidMove(1, 3)); // more than the pile
        game.doMove(1, 2);
        assertTrue(game.isOver());
        assertEquals(1, game.getWinner());
        assertFalse(game.isValidMove(0, 1)); // the game is over
    }
}
