package ss.week3.nim;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ss.week3.nim.players.SmartPlayer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests that, for every pile from 1 to 30 that is not a multiple of 4, that a SmartPlayer leaves a
 * multiple of 4.
 */
public class SmartPlayerTest {
    /** Tests the smart player. */
    @Test
    public void testLeaveMultOfFour() {
        for (int pile = 1; pile <= 30 && pile % 4 != 0; pile++) {
            SmartPlayer player = new SmartPlayer("Smart player");
            int remaining = pile - player.takeTurn(pile);
            assertEquals(0, remaining % 4);
        }
    }
}
