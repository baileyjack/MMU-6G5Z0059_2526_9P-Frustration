package jbailey.stu.mmu.frustration.application.engine;

import jbailey.stu.mmu.frustration.core.dice.Dice;
import jbailey.stu.mmu.frustration.core.dice.DiceShaker;
import jbailey.stu.mmu.frustration.core.model.Board;
import jbailey.stu.mmu.frustration.core.model.Player;
import jbailey.stu.mmu.frustration.core.model.Turn;
import jbailey.stu.mmu.frustration.utilities.dice.FixedDiceTestHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {

    DiceShaker shaker;

    @BeforeEach
    void setUp() {
        Dice fixedDice1 = new FixedDiceTestHelper(5);
        Dice fixedDice2 = new FixedDiceTestHelper(4);
        shaker = new DiceShaker(List.of(fixedDice1, fixedDice2));
    }

    @Test
    void gameRunsToCompletionWithTwoPlayers() {
        Board board = new Board(18, 3);
        Dice fixedDice1 = new FixedDiceTestHelper(12);
        Dice fixedDice2 = new FixedDiceTestHelper(12);
        DiceShaker shaker = new DiceShaker(List.of(fixedDice1, fixedDice2));
        GameEngine engine = new GameEngine(board, shaker, List.of("Red", "Blue"));

        assertDoesNotThrow(engine::playGame);
        assertTrue(engine.getTotalTurns() > 0);
    }

    @Test
    void gameRunsToCompletionWithFourPlayers() {
        Board board = new Board(20, 3);
        GameEngine engine = new GameEngine(board, shaker, List.of("Red", "Blue", "Green", "Yellow"));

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
        GameEngine engine = new GameEngine(board, shaker, List.of("Red", "Blue", "Green"));

        engine.playGame();

        int totalTurns = engine.getTotalTurns();

        assertEquals(7, totalTurns);
    }

    @Test
    void turnsAreRecordedForEachRoll() {
        Board board = new Board(12, 2);
        Dice dice = new FixedDiceTestHelper(3);
        GameEngine engine = new GameEngine(board, shaker, List.of("Red", "Blue"));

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
        Dice dice = new FixedDiceTestHelper(4);
        GameEngine engine = new GameEngine(board, shaker, List.of("SinglePlayer"));

        engine.playGame();

        Player solo = engine.getTurns().get(0).getPlayer();
        assertTrue(solo.hasWon());
    }
}
