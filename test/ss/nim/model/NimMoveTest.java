package ss.nim.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NimMoveTest {
    NimMove move1;
    NimMove move2;

    @BeforeEach
    public void setUp() {
        move1 = new NimMove(1, 3);
        move2 = new NimMove(1, 3);
    }

    /** Tests that two equal moves are actually equal. */
    @Test
    public void testEqualMoves() {
        assertEquals(move1, move2);
    }

    /** Tests that collections of moves find a move equal to one of their elements. */
    @Test
    public void testCollections() {
        List<NimMove> list = new ArrayList<>();
        Set<NimMove> set = new HashSet<>();
        list.add(move1);
        set.add(move1);
        assertTrue(list.contains(move2));
        assertTrue(set.contains(move2));
    }
}