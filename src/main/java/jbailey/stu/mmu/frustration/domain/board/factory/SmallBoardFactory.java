package jbailey.stu.mmu.frustration.domain.board.factory;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Implementation of BoardFactory for a Small Board
 */
@RequiredArgsConstructor
public class SmallBoardFactory implements BoardFactory {

    private final LoggingPort loggingPort;
    /**
     * Creates a small board with an implementation of the BoardFactory createBoard() method
     * Although not strictly necessary here, @Override is used to ensure (at compile time) that the method signature is correct
     * @return a new Board with 18 spaces and a tail length of 3
     */
    @Override
    public Board createBoard() {
        loggingPort.debug("Creating Small Board");
        return new Board(18, 3, loggingPort);
    }
}
