package jbailey.stu.mmu.frustration.domain.state;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;
import jbailey.stu.mmu.frustration.service.GameEngine;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Game state for ready-to-play (i.e. the game has been set up)
 */
@RequiredArgsConstructor
public class ReadyState implements GameState {

    private final LoggingPort loggingPort;

    @Override
    public void startGame(GameEngine context) {
        loggingPort.state("Transitioning to InPlay state...");
        context.setState(new InPlayState(loggingPort));
    }

    @Override
    public void playTurn(GameEngine context, Player player, int roll) {
        loggingPort.warn("Game not started yet. Please call startGame().");
    }
}
