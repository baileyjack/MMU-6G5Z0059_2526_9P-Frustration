package jbailey.stu.mmu.frustration.domain.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;

/**
 * AN interface to decouple board traversal from any implementations (which could cause side effects)
 * This means any implementation, which could involve logging, saving, replaying and require different logic will be indistinct to the Game Engine itself
 */
public interface BoardObserver {
    void onTurnCompleted(Player player, Turn turn);
    void onBoardCompleted(Player player);
}