package jbailey.stu.mmu.frustration.domain.state;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.service.GameEngine;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Active gameplay class, runs the main game loop
 * Transitions to GameOverState
 */
@RequiredArgsConstructor
public class InPlayState implements GameState {

    private final LoggerPort loggerPort;
    @Override
    public void startGame(GameEngine context) {
        loggerPort.state("Game already in play.");
    }

    @Override
    public void playTurn(GameEngine context, Player player, int roll) {
        loggerPort.info("{} turn {} rolls {}", player.getName(), player.getTurnsTaken() + 1, roll);

        boolean canMove = context.getRuleStrategy().isMoveAllowed(player, roll, context.getPlayers());
        Turn turn;
        if (canMove) {
            turn = player.takeTurn(roll);
        } else {
            turn = player.takeInvalidTurn(roll);
        }
        context.getTurns().add(turn);

        if (player.hasWon()) {
            loggerPort.info("{} has won the game!", player.getName());
            loggerPort.state("Transitioning to GameOver state...");
            context.setState(new GameOverState(loggerPort));
        }
    }
}
