package jbailey.stu.mmu.frustration.domain.state;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.service.GameEngine;

/**
 * State interface which can be implemented by any game state class and for state transitions
 */
public interface GameState {
    void playTurn(GameEngine context, Player player, int roll);
    void startGame(GameEngine context);
}