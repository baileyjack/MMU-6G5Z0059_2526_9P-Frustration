package jbailey.stu.mmu.frustration.domain.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;

/**
 * AN interface to decouple board traversal from any implementations (which could cause side effects).
 * Any implementation of this observer, which could involve logging, saving, replaying will be indistinct to the Game Engine
 */
public interface BoardObserver {
    void onTurnCompleted(Player player, Turn turn);
    void onBoardCompleted(Player player);
}