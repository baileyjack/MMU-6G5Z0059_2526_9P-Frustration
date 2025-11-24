package jbailey.stu.mmu.frustration.core.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.core.player.Player;

/**
 * AN interface to decouple board traversal from any implementations (which could cause side effects)
 * This means any implementation, which could involve logging, saving, replaying and require different logic will be indistinct to the Game Engine itself
 */
public interface BoardObserver {
    void onPlayerMoved(Player player, String newPosition);
    void onTailEntered(Player player, String tailPosition);
    void onBoardCompleted(Player player);
}
