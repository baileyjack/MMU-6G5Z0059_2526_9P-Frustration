package jbailey.stu.mmu.frustration.domain.board.resolve;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.factory.BoardFactory;
import jbailey.stu.mmu.frustration.domain.board.factory.LargeBoardFactory;
import jbailey.stu.mmu.frustration.domain.board.factory.SmallBoardFactory;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Resolves the BoardFactory when using a defined scenario game. Required to resolve the String value given in a JSON scenario, and convert to a BoardFactory implementation
 */
@RequiredArgsConstructor
public class BoardFactoryResolver {

    private final LoggingPort loggingPort;

    public BoardFactory resolve(String boardSize) {
        switch (boardSize.toLowerCase()) {
            case "smallboard": return new SmallBoardFactory(loggingPort);
            case "largeboard": return new LargeBoardFactory(loggingPort);
            default: throw new IllegalArgumentException("Invalid board size: " + boardSize);
        }
    }

}
