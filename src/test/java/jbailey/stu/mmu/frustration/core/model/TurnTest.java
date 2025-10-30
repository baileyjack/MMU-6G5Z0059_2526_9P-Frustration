package jbailey.stu.mmu.frustration.core.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TurnTest {

    private Player player;
    private Turn turn;

    @BeforeEach
    void testPlayerAndTurnSetUp() {
        player = new Player("Red", Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "R1", "R2", "R3"));
        turn = new Turn(player, 5, "2", "7");
    }

    @Test
    void testTurnStoresPlayerReference() {
        assertEquals(player, turn.getPlayer());
    }

    @Test
    void testTurnStoresRollValue() {
        assertEquals(5, turn.getRoll());
    }

    @Test
    void testTurnStoresPlayerBeforePosition() {
        assertEquals("2", turn.getBeforePosition());
    }

    @Test
    void testTurnStoresPlayerAfterPosition() {
        assertEquals("7", turn.getAfterPosition());
    }
}
