package jbailey.stu.mmu.frustration.core.player;

// Package Imports
import jbailey.stu.mmu.frustration.core.board.Board;
import jbailey.stu.mmu.frustration.core.board.path.PlayerPath;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

// Framework Imports
import lombok.Getter;

/**
 * Player represents a participant in the game.
 * Tracks position and turns
 * Delegates path traversal
 * Notifies board of events
 *
 * Design patterns:
 * Observer (via Board notifications)
 * Command (optional: moves encapsulated as Turn objects)
 *
 * SOLID:
 * S: Manages player state only
 * D: Depends on Board abstraction for notifications
 */
public class Player {
    @Getter
    private final String name;
    private final PlayerPath path;
    private final Board board;
    @Getter
    private int positionIndex = 0;
    @Getter
    private int turnsTaken = 0;

    public Player(String name, PlayerPath path, Board board) {
        this.name = name;
        this.path = path;
        this.board = board;
        GlobalLogger.getLogger().info("Player {} was created with a game path of: {}", name, path.toString());
    }

    public Turn takeTurn(int roll) {
        turnsTaken++;
        String before = getCurrentPosition();
        positionIndex = Math.min(positionIndex + roll, path.size() - 1);
        String after = getCurrentPosition();

        GlobalLogger.getLogger().notify("Player {} notifying the board of their move", this.name);
        board.notifyPlayerMoved(this, after);
        if (after.startsWith(name)) {
            GlobalLogger.getLogger().notify("Player {} notifying the board that they entered their tail", this.name);
            board.notifyTailEntered(this, after);
        }
        if (hasWon()) {
            GlobalLogger.getLogger().notify("Player {} notifying the board that they have won", this.name);
            board.notifyBoardCompleted(this);
        }
        GlobalLogger.getLogger().info("{} has taken {} turns. This turn has the following details: roll: {}, position before the roll: {}, position after the roll: {}\n", this.name, turnsTaken, roll, before, after);
        return new Turn(this, roll, before, after);
    }

    public Turn takeInvalidTurn(int roll) {
        turnsTaken++;
        String before = getCurrentPosition();
        GlobalLogger.getLogger().info("{} has taken {} turns. This turn violated a game rule so they did not move: roll: {}, position before the roll: {} \n", this.name, turnsTaken, roll, before, before);
        return new Turn(this, roll, before, before);
    }

    public String getCurrentPosition() { return path.getPosition(positionIndex); }
    public boolean hasWon() { return positionIndex >= path.size() - 1; }
    public int getPathSize() {
        return path.size();
    }
    public String getPositionAt(int index) {
        return path.getPosition(index);
    }

}
