package jbailey.stu.mmu.frustration.domain.board;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.observer.BoardObserver;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.lang.NonNull;

// Java Imports
import java.util.ArrayList;
import java.util.List;

@Setter
@RequiredArgsConstructor
public class Board {
    @NonNull private final int boardSize;
    @NonNull private final int tailLength;
    private final List<BoardObserver> observers = new ArrayList<>();

    private final LoggerPort loggerPort;

    public void addObserver(BoardObserver observer) {
        loggerPort.debug("Board: Adding board observer {}", observer.getClass().getSimpleName());
        observers.add(observer);
    }

    public void notifyTurnCompleted(Player player, Turn turn) {
        loggerPort.notify("Board: Notifying all board observers of player {}'s turn", player.getName());
        for (BoardObserver observer : observers) {
            loggerPort.debug("Board: Notifying {} observer of player {}'s turn", observer.getClass().getSimpleName(), player.getName());
            observer.onTurnCompleted(player, turn);
        }
    }
    
    public void notifyBoardCompleted(Player player) {
        loggerPort.notify("Board: Notifying all board observers of a game win for: {}", player.getName());
        for (BoardObserver observer : observers) {
            loggerPort.debug("Board: Notifying {} observer of player {} winning the game", observer.getClass().getSimpleName(), player.getName());
            observer.onBoardCompleted(player);
        }
    }


    public int getBoardSize() {
        return boardSize;
    }

    public int getTailLength() {
        return tailLength;
    }
}
