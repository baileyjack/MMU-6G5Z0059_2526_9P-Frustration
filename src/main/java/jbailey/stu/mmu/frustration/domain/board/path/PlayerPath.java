package jbailey.stu.mmu.frustration.domain.board.path;

// Java Imports
import java.util.List;

/**
 * Represents the sequence of positions a player must traverse along the board.
 */
public class PlayerPath {
    private final List<String> positions;

    public PlayerPath(List<String> positions) {
        this.positions = positions;
    }

    public int size() {
        return positions.size();
    }

    /**
     * Gets a position as a String given the index of that position in the List. (As tail positions contain player names, this must be a String)
     * @param index the List index to get the player position from
     * @return the String value of the player's position
     */
    public String getPosition(int index) {
        return positions.get(Math.min(index, positions.size() - 1));
    }

    @Override
    public String toString() {
        return positions.toString();
    }
}
