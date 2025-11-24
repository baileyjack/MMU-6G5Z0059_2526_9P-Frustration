package jbailey.stu.mmu.frustration.core.board.factory;

// Package Imports
import jbailey.stu.mmu.frustration.core.board.Board;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

public class SmallBoardFactory implements BoardFactory {

    /**
     * Creates a small board with an implementation of the BoardFactory createBoard() method
     * Although not strictly necessary here, @Override is used to ensure (at compile time) that the method signature is correct
     * @return a new Board with 18 spaces and a tail length of 3
     */
    @Override
    public Board createBoard() {
        GlobalLogger.getLogger().debug("Creating Small Board");
        return new Board(18, 3);
    }
}
