package jbailey.stu.mmu.frustration.domain.board.path;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

// Java Imports
import java.util.ArrayList;
import java.util.List;

/**
 * Builder for PlayerPath.
 * Constructs path positions based on board size, tail length, start index, and player ID
 *
 * Builder design pattern: Encapsulates complex path construction
 *
 * SOLID:
 * S: Only builds paths
 * O: New construction rules can be added without modifying PlayerPath
 */
@RequiredArgsConstructor
public class PlayerPathBuilder {

    private final LoggingPort loggingPort;

    private int boardSize;
    private int tailLength;
    private int startIndex;
    private String playerId;

    public PlayerPathBuilder withBoardSize(int boardSize) {
        loggingPort.debug("Path Builder: Board size {}", boardSize);
        this.boardSize = boardSize;
        return this;
    }

    public PlayerPathBuilder withTailLength(int tailLength) {
        loggingPort.debug("Path Builder: Tail length {}", tailLength);
        this.tailLength = tailLength;
        return this;
    }

    public PlayerPathBuilder startingAt(int startIndex) {
        loggingPort.debug("Path Builder: Player starting index: {}", startIndex);
        this.startIndex = startIndex;
        return this;
    }

    public PlayerPathBuilder forPlayer(String playerId) {
        loggingPort.debug("Path Builder: Currently building for {}", playerId);
        this.playerId = playerId;
        return this;
    }

    public PlayerPath build() {
        loggingPort.info("Building Path for {} with board size: {}, tail length: {}, player starting index: {}", playerId, boardSize, tailLength, startIndex, tailLength, startIndex);
        List<String> positions = new ArrayList<>();

        for (int i = 0; i < boardSize; i++) {
            int position = ((startIndex + i) % boardSize) + 1;
            positions.add(String.valueOf(position));
        }

        for (int i = 1; i <= tailLength; i++) {
            positions.add(playerId + i);
        }

        loggingPort.debug("Path positions for player: {} are {}", playerId, positions.toString());

        return new PlayerPath(positions);
    }
}
