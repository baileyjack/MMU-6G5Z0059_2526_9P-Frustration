package jbailey.stu.mmu.frustration.core.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.core.player.Player;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

/**
 * Implements BoardObserver methods to log board events for demonstration and debugging
 */
public class LoggingBoardObserver implements BoardObserver {

    @Override
    public void onPlayerMoved(Player player, String newPosition) {
        GlobalLogger.getLogger().notify("Observer: Board Updated: Player {} moved to {}", player.getName(), newPosition);
    }

    @Override
    public void onTailEntered(Player player, String tailPosition) {
        GlobalLogger.getLogger().notify("Observer: Board Updated: Player {} entered tail at {}", player.getName(), tailPosition);
    }

    @Override
    public void onBoardCompleted(Player player) {
        GlobalLogger.getLogger().notify("Observer: Board Updated: Player {} completed the board!", player.getName());
    }
}
