package jbailey.stu.mmu.frustration.core.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player redTestPlayer;
    private Player blueTestPlayer;

    @BeforeEach
    void setUpPlayerTest() {
        redTestPlayer = new Player("Red", Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "R1", "R2", "R3"));
        blueTestPlayer = new Player("Blue", Arrays.asList("10", "11", "12", "13", "14", "15", "16", "17", "18", "1", "2", "3", "4", "5", "6", "7", "8", "9", "B1", "B2", "B3"));

    }

    @Test
    void testRedPlayerStartsAtFirstPosition() {
        assertEquals("1", redTestPlayer.getCurrentPosition());
    }

    @Test
    void testBluePlayerStartsAtTenthPosition() {
        assertEquals("10", blueTestPlayer.getCurrentPosition());
    }

    @Test
    void testMoveAdvancesRedPlayerAlongRedPath() {
        redTestPlayer.move(2);
        assertEquals("3", redTestPlayer.getCurrentPosition());
    }

    @Test
    void testMoveAdvancesBluePlayerAlongBluePath() {
        blueTestPlayer.move(2);
        assertEquals("12", blueTestPlayer.getCurrentPosition());
    }

    @Test
    void testRedPlayerWinsWhenReachingEndOfBoard() {
        redTestPlayer.move(20); // overshoot
        assertTrue(redTestPlayer.hasWon());
    }

    @Test
    void testBluePlayerWinsWhenReachingEndOfBoard() {
        blueTestPlayer.move(20); // overshoot
        assertTrue(blueTestPlayer.hasWon());
    }

    @Test
    void testPlayerTurnsTakenIncrementsOnMove() {
        redTestPlayer.move(1);
        blueTestPlayer.move(1);
        assertEquals(1, redTestPlayer.getTurnsTaken());
        assertEquals(1, blueTestPlayer.getTurnsTaken());
    }
}
