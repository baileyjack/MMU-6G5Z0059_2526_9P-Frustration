package jbailey.stu.mmu.frustration.domain.board;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.observer.BoardObserver;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

// Java Imports
import java.util.ArrayList;
import java.util.List;

/**
 * The Board for the Simple Frustration game
 */
@Setter
@RequiredArgsConstructor
public class Board {
    @Getter
    private final int boardSize;
    @Getter
    private final int tailLength;
    private final List<BoardObserver> observers = new ArrayList<>();

    private final LoggingPort loggingPort;

    /**
     * Adds an observer to the Board
     * @param observer any BoardObserver object
     */
    public void addObserver(BoardObserver observer) {
        loggingPort.debug("Board: Adding board observer {}", observer.getClass().getSimpleName());
        observers.add(observer);
    }

    /**
     * Notifies each BoardObserver on the board when a Player completes their turn (delegates to each observer)
     * @param player the Player who took the turn
     * @param turn the Turn object for the given Player's move
     */
    public void notifyTurnCompleted(Player player, Turn turn) {
        loggingPort.notify("Board: Notifying all board observers of player {}'s turn", player.getName());
        for (BoardObserver observer : observers) {
            loggingPort.debug("Board: Notifying {} observer of player {}'s turn", observer.getClass().getSimpleName(), player.getName());
            observer.onTurnCompleted(player, turn);
        }
    }

    /** Notifies each BoardObserver on the board when a Player completes the Board (delegates to each observer)
     * @param player the Player who took the turn
     */
    public void notifyBoardCompleted(Player player) {
        loggingPort.notify("Board: Notifying all board observers of a game win for: {}", player.getName());
        for (BoardObserver observer : observers) {
            loggingPort.debug("Board: Notifying {} observer of player {} winning the game", observer.getClass().getSimpleName(), player.getName());
            observer.onBoardCompleted(player);
        }
    }
}
