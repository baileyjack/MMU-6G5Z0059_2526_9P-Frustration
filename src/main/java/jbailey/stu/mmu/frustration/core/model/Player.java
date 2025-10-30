package jbailey.stu.mmu.frustration.core.model;

import lombok.Getter;

import java.util.List;

/**
 * A game player
 * Stores name, game path and current position on the board
 * Tracks how many turns the player has taken
 * Provides movement methods along the player's path
 * Provides method to determine if the player has won the game
 */
public class Player {
    @Getter
    private final String name;
    private final List<String> path;
    private int positionIndex = 0;
    private int turnsTaken = 0;

    public Player(String name, List<String> path) {
        this.name = name;
        this.path = path;
    }

    /**
     * Gets the current position for the player
     * The implementation here ensures it is not possible to go out-of-bounds with the 'path' array that the player traverses.
     * If positionIndex is larger than the last valid index of the list, it will instead use path.size() - 1.
     * i.e. If the player position is too big, use the last element of the list instead - i.e. end of the board.
     * @return the current position of the player
     */
    public String getCurrentPosition() {
        return path.get(Math.min(positionIndex, path.size() - 1));
    }

    /**
     * Increases the position of the player by the given number of steps (from a die roll)
     * @param steps as a whole number of steps
     */
    public void move(int steps) {
        positionIndex += steps;
        turnsTaken++;
    }

    /**
     * Determines if a player has reached the end of their path
     * @return true / false
     */
    public boolean hasWon() {
        return positionIndex >= path.size() - 1;
    }

    public int getTurnsTaken() {
        return turnsTaken;
    }
}
