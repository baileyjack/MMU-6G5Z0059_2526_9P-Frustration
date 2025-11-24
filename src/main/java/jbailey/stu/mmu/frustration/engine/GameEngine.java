package jbailey.stu.mmu.frustration.engine;

// Package Imports
import jbailey.stu.mmu.frustration.core.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.core.board.Board;
import jbailey.stu.mmu.frustration.core.player.Player;
import jbailey.stu.mmu.frustration.core.player.Turn;
import jbailey.stu.mmu.frustration.core.rules.CompositeRuleStrategy;
import jbailey.stu.mmu.frustration.core.rules.RuleStrategy;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

// External Imports
import java.util.ArrayList;
import java.util.List;

/**
 * GameEngine does the actual gameplay loop.
 * Iterates through players in turn order
 * Rolls dice using a DiceShaker (Strategy pattern) adn Applies optional RuleStrategy (Strategy pattern)
 * Records each Turn as a turn object
 *
 * Implements the used design patterns:
 * Strategy: DiceShaker, RuleStrategy
 * Decorator: LoggingDiceShakerDecorator
 * Observer: Board notifications for saving or something simialr
 * tate if I feel like it : Ready, InPlay, GameOver states
 *
 * SRP: Focused on orchestrating gameplay only.
 */
public class GameEngine {
    private final Board board;
    private final List<Player> players;
    private final DiceShaker diceShaker;
    private final CompositeRuleStrategy ruleStrategy = new CompositeRuleStrategy();
    private final List<Turn> turns = new ArrayList<>();

    public GameEngine(Board board, DiceShaker diceShaker, List<Player> players) {
        this.board = board;
        this.diceShaker = diceShaker;
        this.players = players;
    }

    public GameEngine addRule(RuleStrategy rule) {
        ruleStrategy.addRule(rule);
        return this;
    }

    public void playGame() {
        boolean gameWon = false;
        while (!gameWon) {
            for (Player player : players) {
                GlobalLogger.getLogger().info("Player {} is taking a turn", player.getName());
                int roll = diceShaker.shake();
                boolean canMove = ruleStrategy.isMoveAllowed(player, roll, players);
                Turn turn;
                if (canMove) {
                    turn = player.takeTurn(roll);
                    }
                else {
                    turn = player.takeInvalidTurn(roll);
                }
                turns.add(turn);
                if (player.hasWon()) {
                    gameWon = true;
                    GlobalLogger.getLogger().info("{} has won the game!", player.getName());
                    break;
                }
            }
        }
    }

    public int getTotalTurns() {
        int totalTurns = 0;
        for (Player player : players) {
            totalTurns += player.getTurnsTaken();
        }
        return totalTurns;
    }
}
