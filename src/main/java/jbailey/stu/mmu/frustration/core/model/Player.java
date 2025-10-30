package jbailey.stu.mmu.frustration.core.model;

import java.util.List;

/**
 * A game player
 * Stores name, game path and current position on the board
 * Tracks how many turns the player has taken
 * Provides movement methods along the player's path
 * Provides method to determine if the player has won the game
 */
public class Player {
    private final String name;
    private final List<String> path;
    private int positionIndex = 0;
    private int turnsTaken = 0;

    public Player(String name, List<String> path) {
        this.name = name;
        this.path = path;
    }

    public String getName() { // TODO: return player name
        return null;
    }

    public String getCurrentPosition() { // TODO: return current player position on the path
        return null;
    }

    public void move(int steps) { // TODO: move the player along their path by the given int
    }

    public boolean hasWon() { // TODO: check if the player has reached the end of their path
        return false;
    }

    public int getTurnsTaken() { // TODO: return the number of turns taken
        return 0;
    }
}
