package ss.week3.nim;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ss.week3.nim.players.Tournament;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Tests the game with scripted players.
 */
public class NimMatchTest {
    private NimGame game;

    @BeforeEach
    public void setUp() {
        game = new NimGame(10);
    }

    /** Tests that the player who takes the last match wins. */
    @Test
    public void testWinner() {
        ScriptedPlayer player0 = new ScriptedPlayer("player0", new int[] {3, 2});
        ScriptedPlayer player1 = new ScriptedPlayer("player1", new int[] {3, 2});
        NimMatch match = new NimMatch(player0, player1, game.getPile());
        assertEquals(player1, match.play(true));
    }

    /** Tests that illegal moves make the player take 1 match. */
    @Test
    public void testIllegalMoves() {
        ScriptedPlayer player0 = new ScriptedPlayer("player0", new int[] {3, 4, 0});
        ScriptedPlayer player1 = new ScriptedPlayer("player1", new int[] {2, 2, 1});

        NimMatch match = new NimMatch(player0, player1, game.getPile());
        assertEquals(player1, match.play(true));
    }

    /** Tests that recordWin can be called from this test file. */
    @Test
    public void testRecordWin() {
        ScriptedPlayer player0 = new ScriptedPlayer("player0", new int[] {3, 4, 0});
        player0.recordWin();
        assertEquals(1, player0.getWins());
    }
}
