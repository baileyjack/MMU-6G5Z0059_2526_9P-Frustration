package jbailey.stu.mmu.frustration.domain.state;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import jbailey.stu.mmu.frustration.service.GameEngine;

// External Imports
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class GameOverState implements GameState {
    private final LoggerPort loggerPort;

    @Override
    public void startGame(GameEngine context) {
        loggerPort.state("Game Over. Cannot restart.");
    }

    @Override
    public void playTurn(GameEngine context, Player player, int roll) {
        loggerPort.state("Game Over. No more moves allowed.");
    }
}
