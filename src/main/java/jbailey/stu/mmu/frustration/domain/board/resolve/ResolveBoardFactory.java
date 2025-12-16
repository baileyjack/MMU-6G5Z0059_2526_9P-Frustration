package jbailey.stu.mmu.frustration.domain.board.resolve;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.factory.BoardFactory;
import jbailey.stu.mmu.frustration.domain.board.factory.LargeBoardFactory;
import jbailey.stu.mmu.frustration.domain.board.factory.SmallBoardFactory;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ResolveBoardFactory {

    private final LoggerPort loggerPort;

    public BoardFactory resolve(String boardSize) {
        switch (boardSize.toLowerCase()) {
            case "smallboard": return new SmallBoardFactory(loggerPort);
            case "largeboard": return new LargeBoardFactory(loggerPort);
            default: throw new IllegalArgumentException("Invalid board size: " + boardSize);
        }
    }

}
