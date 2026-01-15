package jbailey.stu.mmu.frustration.domain.player;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.board.path.PlayerPath;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;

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
@RequiredArgsConstructor
public class Player {
    @Getter @NonNull private final String name;
    @NonNull private final PlayerPath path;
    @NonNull private final Board board;
    private final LoggingPort loggingPort;
    @Getter private int positionIndex = 0;
    @Getter private int turnsTaken = 0;

    public Turn takeTurn(int roll) {
        turnsTaken++;
        String before = getCurrentPosition();
        positionIndex = Math.min(positionIndex + roll, path.size() - 1);
        String after = getCurrentPosition();

        Turn turn = new Turn(this, roll, before, after);

        loggingPort.notify("Player {} notifying the board of their completed turn", this.name);
        board.notifyTurnCompleted(this, turn);

        if (hasWon()) {
            loggingPort.notify("Player {} notifying the board that they have won", this.name);
            board.notifyBoardCompleted(this);
        }

        loggingPort.info(
                "{} moves from position {} to Position {}\n", this.name, before, after
        );

        return turn;
    }

    public Turn takeInvalidTurn(int roll) {
        turnsTaken++;
        String before = getCurrentPosition();

        Turn turn = new Turn(this, roll, before, before);

        loggingPort.notify("Player {} notifying the board of their invalid turn", this.name);
        board.notifyTurnCompleted(this, turn);

        loggingPort.info(
                "{} has taken {} turns. Invalid turn: roll = {}, position = {}\n",
                this.name, turnsTaken, roll, before
        );

        return turn;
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
