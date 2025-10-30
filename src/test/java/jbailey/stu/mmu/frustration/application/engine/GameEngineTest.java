package jbailey.stu.mmu.frustration.application.engine;

import jbailey.stu.mmu.frustration.core.dice.Dice;
import jbailey.stu.mmu.frustration.core.model.Board;
import jbailey.stu.mmu.frustration.core.model.Player;
import jbailey.stu.mmu.frustration.core.model.Turn;
import jbailey.stu.mmu.frustration.utilities.FixedDice;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {

    @Test
    void gameRunsToCompletionWithTwoPlayers() {
        Board board = new Board(18, 3);
        Dice dice = new FixedDice(12);
        GameEngine engine = new GameEngine(board, dice, List.of("Red", "Blue"));

        assertDoesNotThrow(engine::playGame);
        assertTrue(engine.getTotalTurns() > 0);
    }

    @Test
    void gameRunsToCompletionWithFourPlayers() {
        Board board = new Board(20, 3);
        Dice dice = new FixedDice(6);
        GameEngine engine = new GameEngine(board, dice, List.of("Red", "Blue", "Green", "Yellow"));

        engine.playGame();

        boolean didPlayerWin = engine.getTurns().stream()
                .anyMatch(turn -> turn.getPlayer().hasWon());
        assertTrue(didPlayerWin);

        // All players should have taken at least one turn given the die rolls we determined
        for (Player player : engine.getTurns().stream().map(Turn::getPlayer).distinct().toList()) {
            assertTrue(player.getTurnsTaken() > 0, player.getName() + " should have taken at least one turn");
        }
    }

    @Test
    void totalTurnsIsSumOfAllPlayersTurns() {
        Board board = new Board(18, 3);
        Dice dice = new FixedDice(9);
        GameEngine engine = new GameEngine(board, dice, List.of("Red", "Blue", "Green"));

        engine.playGame();

        int totalTurns = engine.getTotalTurns();

        assertEquals(7, totalTurns);
    }

    @Test
    void turnsAreRecordedForEachRoll() {
        Board board = new Board(12, 2);
        Dice dice = new FixedDice(3);
        GameEngine engine = new GameEngine(board, dice, List.of("Red", "Blue"));

        engine.playGame();

        for (Turn turn : engine.getTurns()) {
            assertNotNull(turn.getPlayer());
            assertTrue(turn.getRoll() > 0);
            assertNotNull(turn.getBeforePosition());
            assertNotNull(turn.getAfterPosition());
        }
    }

    @Test
    void gameCanHandleSinglePlayer() {
        Board board = new Board(10, 2);
        Dice dice = new FixedDice(4);
        GameEngine engine = new GameEngine(board, dice, List.of("SinglePlayer"));

        engine.playGame();

        Player solo = engine.getTurns().get(0).getPlayer();
        assertTrue(solo.hasWon());
    }
}
