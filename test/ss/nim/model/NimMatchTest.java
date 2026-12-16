package ss.nim.model;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ss.nim.ui.HumanPlayer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NimMatchTest {
    private List<Integer> piles;

    @BeforeEach
    void setUp() {
        piles = List.of(3, 4, 5);
    }

    /** Tests a scripted match where the second player wins. */
    @Test
    public void testSecondPlayerWins() {
        NimMatch match = new NimMatch(
                new ScriptedPlayer("first", List.of(
                        new NimMove(0, 3),
                        new NimMove(1, 3)
                )),
                new ScriptedPlayer("second", List.of(
                        new NimMove(1, 1),
                        new NimMove(2, 5)
                )),
                List.of(3, 4, 5)
        );
        match.play(false);
        assertEquals(1, match.getGame().getWinner());
    }

    /** Tests that an exception is thrown when a player makes an illegal move. */
    @Test
    public void testInvalidMove() {
        NimMatch match = new NimMatch(
                new ScriptedPlayer("first", List.of(
                        new NimMove(0, 100),
                        new NimMove(1, 3)
                )),
                new ScriptedPlayer("second", List.of(
                        new NimMove(1, 1),
                        new NimMove(2, 5)
                )),
                List.of(3, 4, 5)
        );
        assertThrows(IllegalStateException.class, () -> match.play(false));
    }
}