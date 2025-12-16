package jbailey.stu.mmu.frustration.domain.state;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.service.GameEngine;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Game state for ready-to-play (i.e. the game has been set up)
 */
@RequiredArgsConstructor
public class ReadyState implements GameState {

    private final LoggerPort loggerPort;

    @Override
    public void startGame(GameEngine context) {
        loggerPort.state("Transitioning to InPlay state...");
        context.setState(new InPlayState(loggerPort));
    }

    @Override
    public void playTurn(GameEngine context, Player player, int roll) {
        loggerPort.warn("Game not started yet. Please call startGame().");
    }
}
