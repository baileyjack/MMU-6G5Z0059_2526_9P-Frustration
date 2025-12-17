package jbailey.stu.mmu.frustration.domain.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Implements the BoardObserver methods to log board events for debugging, notifications and logging
 */
@RequiredArgsConstructor
public class LoggingBoardObserver implements BoardObserver {

    private final LoggingPort loggingPort;

    /**
     * Called when a turn is completed by a player
     * @param player the player who the turn relates to
     * @param turn the Turn object for the given player
     */
    @Override
    public void onTurnCompleted(Player player, Turn turn) {
        loggingPort.notify(
                "Observer: Turn Completed: Player {} rolled {} → {} → {}",
                player.getName(),
                turn.getRoll(),
                turn.getBeforePosition(),
                turn.getAfterPosition()
        );
    }

    /**
     * Called when the board is completed by any player
     * @param player the player who completed the board
     */
    @Override
    public void onBoardCompleted(Player player) {
        loggingPort.notify(
                "Observer: Board Completed: Player {} has finished the board!",
                player.getName()
        );
    }
}