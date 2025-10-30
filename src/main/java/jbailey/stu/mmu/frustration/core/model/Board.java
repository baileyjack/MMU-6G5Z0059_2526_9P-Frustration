package jbailey.stu.mmu.frustration.core.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * A game board
 * Handles board size, tail length, the movement path along the board
 * Provides access to the layout of the board for other methods
 * Provides logic for tail entry
 */
@Getter
public class Board {
    private final int boardSize;
    private final int tailLength;

    public Board(int boardSize, int tailLength) {
        this.boardSize = boardSize;
        this.tailLength = tailLength;
    }

    /**
     * Creates a player path for a player based on their starting index and the board size
     * @param startIndex as a whole number which defines the Index array in which this starts
     * @param playerId the player 'colour letter' to create the tail with
     * @return the player's path as a List of strings from the start of a player board, to the end of their tail
     */
    public List<String> generatePath(int startIndex, String playerId) {
        List<String> path = new ArrayList<>();

        /*
        Main circular track which may be any size.
        Creates an array of this size which acts as one player's 'personal board'
        Math (modulo %) ensures that when we reach the final valid index of the board, we wrap back around to 1
         */
        for (int i = 0; i < boardSize; i++) {
            int position = ((startIndex + i) % boardSize) + 1;
            path.add(String.valueOf(position));
        }

        /*
        Add tail positions with PlayerID followed by a number for the length of the tail
         */
        for (int i = 1; i <= tailLength; i++) {
            path.add(playerId + i);
        }

        return path;
    }
}
