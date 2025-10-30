package jbailey.stu.mmu.frustration.core.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TurnTest {

    private Player redPlayer;
    private Player bluePlayer;
    private Turn redTurn;
    private Turn blueTurn;

    @BeforeEach
    void setUpPlayerAndTurnTest() {
        redPlayer = new Player("Red", Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "R1", "R2", "R3"));
        bluePlayer = new Player("Blue", Arrays.asList("10", "11", "12", "13", "14", "15", "16", "17", "18", "1", "2", "3", "4", "5", "6", "7", "8", "9", "B1", "B2", "B3"));
        redTurn = new Turn(redPlayer, 5, "2", "7");
        blueTurn = new Turn(bluePlayer, 11, "13", "B1");
    }

    @Test
    void testTurnStoresPlayerReference() {
        assertEquals(redPlayer, redTurn.getPlayer());
        assertEquals(bluePlayer, blueTurn.getPlayer());
    }

    @Test
    void testTurnStoresRollValue() {
        assertEquals(5, redTurn.getRoll());
        assertEquals(11, blueTurn.getRoll());
    }

    @Test
    void testTurnStoresPlayerBeforePosition() {
        assertEquals("2", redTurn.getBeforePosition());
        assertEquals("13", blueTurn.getBeforePosition());
    }

    @Test
    void testTurnStoresPlayerAfterPosition() {
        assertEquals("7", redTurn.getAfterPosition());
        assertEquals("B1", blueTurn.getAfterPosition());
    }
}
