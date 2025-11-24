package jbailey.stu.mmu.frustration.core.board.factory;

// Package Imports
import jbailey.stu.mmu.frustration.core.board.Board;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

public class LargeBoardFactory implements BoardFactory {

    /**
     * Creates a large board with an implementation of the BoardFactory createBoard() method
     * Although not strictly necessary here, @Override is used to ensure (at compile time) that the method signature is correct
     * @return a new Board with 36 spaces and a tail length of 6
     */
    @Override
    public Board createBoard() {
        GlobalLogger.getLogger().debug("Creating Large Board");
        return new Board(36, 6);
    }
}
