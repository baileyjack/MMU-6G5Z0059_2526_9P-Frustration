package jbailey.stu.mmu.frustration.domain.board.factory;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Implementation of BoardFactory for a Large Board
 */
@RequiredArgsConstructor
public class LargeBoardFactory implements BoardFactory {

    private final LoggingPort loggingPort;

    /**
     * Creates a large board with an implementation of the BoardFactory createBoard() method
     * Although not strictly necessary here, @Override is used to ensure (at compile time) that the method signature is correct
     * @return a new Board with 36 spaces and a tail length of 6
     */
    @Override
    public Board createBoard() {
        loggingPort.debug("Creating Large Board");
        return new Board(36, 6, loggingPort);
    }
}
