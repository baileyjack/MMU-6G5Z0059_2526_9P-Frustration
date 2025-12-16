package jbailey.stu.mmu.frustration.domain.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Implements BoardObserver methods to log board events for demonstration and debugging
 */
@RequiredArgsConstructor
public class LoggingBoardObserver implements BoardObserver {

    private final LoggerPort loggerPort;
    @Override
    public void onTurnCompleted(Player player, Turn turn) {
        loggerPort.notify(
                "Observer: Turn Completed: Player {} rolled {} → {} → {}",
                player.getName(),
                turn.getRoll(),
                turn.getBeforePosition(),
                turn.getAfterPosition()
        );
    }

    @Override
    public void onBoardCompleted(Player player) {
        loggerPort.notify(
                "Observer: Board Completed: Player {} has finished the board!",
                player.getName()
        );
    }
}