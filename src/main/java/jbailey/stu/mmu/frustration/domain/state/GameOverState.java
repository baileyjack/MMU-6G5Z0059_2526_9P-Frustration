package jbailey.stu.mmu.frustration.domain.state;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;
import jbailey.stu.mmu.frustration.service.GameEngine;

// External Imports
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class GameOverState implements GameState {
    private final LoggingPort loggingPort;

    @Override
    public void startGame(GameEngine context) {
        loggingPort.state("Game Over. Cannot restart.");
    }

    @Override
    public void playTurn(GameEngine context, Player player, int roll) {
        loggingPort.state("Game Over. No more moves allowed.");
    }
}
