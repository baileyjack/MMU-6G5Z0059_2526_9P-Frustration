package jbailey.stu.mmu.frustration.service;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.domain.rules.CompositeRuleStrategy;
import jbailey.stu.mmu.frustration.domain.rules.RuleStrategy;
import jbailey.stu.mmu.frustration.domain.state.GameOverState;
import jbailey.stu.mmu.frustration.domain.state.GameState;
import jbailey.stu.mmu.frustration.domain.state.ReadyState;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.Getter;
import org.springframework.lang.NonNull;

// Java Imports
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
    private final LoggingPort loggingPort;
    private GameState currentState;
    @NonNull private final DiceShaker diceShaker;

    @Getter
    @NonNull private final Board board;
    @Getter
    @NonNull private final List<Player> players;
    @Getter
    private final List<Turn> turns = new ArrayList<>();
    @Getter
    private CompositeRuleStrategy ruleStrategy;

    public GameEngine(Board board, List<Player> players, DiceShaker diceShaker, LoggingPort loggingPort) {
        this.board = board;
        this.players = players;
        this.diceShaker = diceShaker;
        this.loggingPort = loggingPort;

        this.ruleStrategy = new CompositeRuleStrategy(loggingPort);
        this.currentState = new ReadyState(loggingPort);
    }

    public GameEngine addRule(RuleStrategy rule) {
        ruleStrategy.addRule(rule);
        return this;
    }

    public void playGame() {
        startGame();

        boolean gameOver = false;
        while (!gameOver) {
            for (Player player : players) {
                playTurn(player);

                if (currentState instanceof GameOverState) {
                    gameOver = true;
                    break;
                }
            }
        }

        loggingPort.info("Game Over\n");
    }

    public void playGame(List<Integer> rolls) {
        startGame();

        int playerIndex = 0; // Red starts
        for (int roll : rolls) {
            Player currentPlayer = players.get(playerIndex);
            loggingPort.info("Replaying turn: {} rolled {}", currentPlayer.getName(), roll);

            currentState.playTurn(this, currentPlayer, roll);

            playerIndex = (playerIndex + 1) % players.size();
        }

        loggingPort.info("Game Over\n");
    }

    /**
     * Play one turn for a given player
     * @param player to play the turn against
     */
    public void playTurn(Player player) {
        int roll = diceShaker.shake();
        currentState.playTurn(this, player, roll);
    }

    // Overload for when a turn is provided (JSON turns
    public void playTurn(Player player, int roll) {
        currentState.playTurn(this, player, roll);
    }

    /**
     * Transition to a new state
     * @param state the state to transition to
     */
    public void setState(GameState state) {
        this.currentState = state;
    }

    public int getTotalTurns() {
        int totalTurns = 0;
        for (Player player : players) {
            totalTurns += player.getTurnsTaken();
        }
        return totalTurns;
    }

    public void startGame() {
        currentState.startGame(this);
    }
}