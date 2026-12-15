package ss.nim.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests NimGame, without any players.
 */
public class NimGameTest {
    /** A game with piles of 1, 0 and 3 matches. */
    private NimGame game;

    @BeforeEach
    public void setUp() {
        game = new NimGame(List.of(1, 0, 3));
    }

    /** Tests a new game. */
    @Test
    public void testNew() {
        assertEquals(List.of(1, 0, 3), game.getPiles());
        assertEquals(0, game.getCurrentPlayer());
        assertFalse(game.isOver());
        assertEquals(-1, game.getWinner());
    }

    /** Tests that the game copies the list, and getPiles returns a copy. */
    @Test
    public void testCopies() {
        List<Integer> piles = new ArrayList<>(List.of(2, 2));
        NimGame other = new NimGame(piles);
        piles.set(0, 99);
        assertEquals(List.of(2, 2), other.getPiles());
        other.getPiles().set(1, 99);
        assertEquals(List.of(2, 2), other.getPiles());
    }

    /** Tests which moves are valid. */
    @Test
    public void testIsValidMove() {
        assertTrue(game.isValidMove(new NimMove(0, 1)));
        assertTrue(game.isValidMove(new NimMove(2, 3)));
        assertFalse(game.isValidMove(new NimMove(0, 2)));   // too many
        assertFalse(game.isValidMove(new NimMove(1, 1)));   // empty pile
        assertFalse(game.isValidMove(new NimMove(2, 0)));   // nothing
        assertFalse(game.isValidMove(new NimMove(3, 1)));   // no such pile
        assertFalse(game.isValidMove(new NimMove(-1, 1)));  // no such pile
    }

    /** Tests the list of valid moves. */
    @Test
    public void testGetValidMoves() {
        List<NimMove> moves = game.getValidMoves();
        assertEquals(4, moves.size());
        Set<NimMove> expected = Set.of(new NimMove(0, 1),
                new NimMove(2, 1), new NimMove(2, 2), new NimMove(2, 3));
        assertEquals(expected, new HashSet<>(moves));
    }

    /** Tests a move: one pile changes, and the other player is next. */
    @Test
    public void testDoMove() {
        game.doMove(new NimMove(2, 2));
        assertEquals(List.of(1, 0, 1), game.getPiles());
        assertEquals(1, game.getCurrentPlayer());
    }

    /** Tests the end of a game: whoever takes the last match wins. */
    @Test
    public void testWinner() {
        game.doMove(new NimMove(2, 3));  // player 0
        game.doMove(new NimMove(0, 1));  // player 1 takes the last match
        assertTrue(game.isOver());
        assertEquals(1, game.getWinner());
        assertTrue(game.getValidMoves().isEmpty());
        assertFalse(game.isValidMove(new NimMove(0, 1)));
    }

    /** Tests that a copy is independent of the original. */
    @Test
    public void testDeepCopy() {
        game.doMove(new NimMove(2, 1));  // now it is player 1's turn
        NimGame copy = game.deepCopy();
        assertEquals(game.getPiles(), copy.getPiles());
        assertEquals(1, copy.getCurrentPlayer());
        copy.doMove(new NimMove(0, 1));
        assertEquals(List.of(1, 0, 2), game.getPiles());
        assertEquals(1, game.getCurrentPlayer());
    }
}
