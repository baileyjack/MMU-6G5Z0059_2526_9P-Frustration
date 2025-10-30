package jbailey.stu.mmu.frustration.core.model;

import java.util.List;

/**
 * A game board
 * Handles board size, tail length, the movement path along the board
 * Provides access to the layout of the board for other methods
 * Provides logic for tail entry
 */
public class Board {
    private final int boardSize;
    private final int tailLength;

    public Board(int boardSize, int tailLength) {
        this.boardSize = boardSize;
        this.tailLength = tailLength;
    }

    public int getBoardSize() { // TODO: return board size
        return 0;
    }

    public int getTailLength() { // TODO: return length of the board tails
        return 0;
    }

    public List<String> generatePath(int startIndex, String playerId) { // TODO: Create path for player based on the board requirements
        return null;
    }
}
