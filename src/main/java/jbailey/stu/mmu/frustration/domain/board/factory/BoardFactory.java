package jbailey.stu.mmu.frustration.domain.board.factory;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;

/**
 * The interface for creating a board. As this is a factory interface, it is only used for creating the object, not have any business logic.
 * It can be implemented to make any board with its own parameters.
 */
public interface BoardFactory {
    Board createBoard();
}
