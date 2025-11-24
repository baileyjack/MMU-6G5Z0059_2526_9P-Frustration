package jbailey.stu.mmu.frustration.core.board;

// Package Imports
import jbailey.stu.mmu.frustration.core.board.observer.BoardObserver;
import jbailey.stu.mmu.frustration.core.player.Player;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

// Framework Imports
import lombok.Setter;

// External Imports
import java.util.ArrayList;
import java.util.List;

@Setter
public class Board {
    private final int boardSize;
    private final int tailLength;
    private final List<BoardObserver> observers = new ArrayList<>();

    public Board(int boardSize, int tailLength) {
        this.boardSize = boardSize;
        this.tailLength = tailLength;
    }

    public void addObserver(BoardObserver observer) {
        GlobalLogger.getLogger().debug("Board: Adding board observer {}", observer.getClass().getSimpleName());
        observers.add(observer);
    }

    public void notifyPlayerMoved(Player player, String newPosition) {
        GlobalLogger.getLogger().notify("Board: Notifying all board observers of player {}'s movement", player.getName());
        for (BoardObserver observer : observers) {
            GlobalLogger.getLogger().debug("Board: Notifying {} observer of player {}'s movement", observer, player.getName());
            observer.onPlayerMoved(player, newPosition);
        }
    }

    public void notifyTailEntered(Player player, String tailPosition) {
        GlobalLogger.getLogger().notify("Board: Notifying all board observers of player {} entering their tail", player.getName());
        for (BoardObserver observer : observers) {
            GlobalLogger.getLogger().debug("Board: Notifying {} observer of player {} entering their tail", observer, player.getName());
            observer.onTailEntered(player, tailPosition);
        }
    }

    public void notifyBoardCompleted(Player player) {
        GlobalLogger.getLogger().notify("Notifying all board observers of a game win for: {}", player.getName());
        for (BoardObserver observer : observers) {
            GlobalLogger.getLogger().debug("Board: Notifying {} observer of player {} winning the game", observer, player.getName());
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
