package jbailey.stu.mmu.frustration.core.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player player;

    @BeforeEach
    void testPlayerSetUp() {
        player = new Player("Red", Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "R1", "R2", "R3"));
    }

    @Test
    void testPlayerStartsAtFirstPosition() {
        assertEquals("1", player.getCurrentPosition());
    }

    @Test
    void testMoveAdvancesPlayerAlongPath() {
        player.move(2);
        assertEquals("3", player.getCurrentPosition());
    }

    @Test
    void testPlayerWinsWhenReachingEndOfBoard() {
        player.move(20); // overshoot
        assertTrue(player.hasWon());
    }

    @Test
    void testTurnsTakenIncrementsOnMove() {
        player.move(1);
        assertEquals(1, player.getTurnsTaken());
    }
}
